<%@ page import="java.util.List"%>
<%@ page import="com.food.Model.Restaurant"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Feast - Food Delivery</title>

<link rel="stylesheet" href="css/restaurant.css">
<link rel="icon" type="image/png" href="images/logo.jpg">
<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>
<body>

<!-- NAVBAR -->

<nav class="navbar">

    <!--   <div class="logo-section">

        <img src="images/logo.png" class="logo">
        -->

        <div class="logo-section"> 
            <h1><i><strong>Feast</strong></i></h1>
           <!--  <p>Delicious Food Delivered</p> -->
        </div>

    </div>

    <ul class="nav-links">
        <li><a href="#">Home</a></li>
        <li><a href="#">Restaurants</a></li>
        <li><a href="#">Offers</a></li>
        <li><a href="#">Contact</a></li>
    </ul>
  

    <div class="auth">
        <a href="Login.jsp" class="login-btn">Login</a>
        <a href="Register.jsp" class="signup-btn">Sign Up</a>
        <span class="profile"><i class="fa-solid fa-user"></i></span>
    </div>

</nav>





<section class="hero">

    <div class="overlay">

        <h1>
            Delicious Food <br>
            Delivered To Your Door
        </h1>

        <p>
            Order from your favorite restaurants in minutes
        </p>

        <div class="search-box">

            <input
                type="text"
                placeholder="Enter your delivery location">

            <button>
                Search
            </button>

        </div>

    </div>

</section>


<!-- RESTAURANTS -->

<section class="restaurants">

    <div class="heading">

        <h2>Top Restaurants</h2>

        <a href="#">
            View All <i class="fa-solid fa-arrow-right"></i>
        </a>

    </div>

    <div class="restaurant-container">

        <%

        List<Restaurant> list =
        (List<Restaurant>)request.getAttribute("restaurants");

        if(list!=null){

        for(Restaurant r:list){

        %>

        <div class="card">

    <a href="menuServlet?restaurantId=<%=r.getRestaurantId()%>" class="card-link">

        <img src="<%=r.getImgPath()%>" alt="<%=r.getName()%>">

        <div class="card-content">

            <h3><%=r.getName()%></h3>

            <p>
                <i class="fa-solid fa-location-dot"></i>
                <%=r.getAddress()%>
            </p>

            <div class="details">

                <span>
                    <i class="fa-regular fa-clock"></i>
                    <%=r.getDeliveryTime()%> mins
                </span>

                <span class="rating">
                    <i class="fa-solid fa-star"></i>
                    <%=r.getRating()%>
                </span>

            </div>

            <p class="<%=r.getIsActive()==1 ? "open" : "closed"%>">

                <%=r.getIsActive()==1 ? "Open" : "Closed"%>

            </p>

        </div>

    </a>

</div>

        <%
        }
        }
        %>

    </div>

</section>


<!-- FEATURES -->

<section class="features">

   <div class="feature">
    <i class="fa-solid fa-truck"></i>
    <h3>Fast Delivery</h3>
    <p>Quick delivery at your doorstep</p>
</div>
    <div class="feature">
    <i class="fa-solid fa-tags"></i>
    <h3>Best Offers</h3>
    <p>Best deals everyday</p>
</div>

    <div class="feature">
    <i class="fa-solid fa-shield-halved"></i>
    <h3>Safe Payment</h3>
    <p>100% secure payment</p>
</div>
   <div class="feature">
    <i class="fa-solid fa-headset"></i>
    <h3>24/7 Support</h3>
    <p>We are here to help</p>
</div>

</section>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.food.Model.Menu" %>

<!DOCTYPE html>
<html>

<head>

<meta charset="UTF-8">

<title>Feast Menu</title>

<link rel="stylesheet" href="css/Menu.css">

<link rel="icon" href="images/logo.jpg">

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

</head>

<body>

<!-- NAVBAR -->

<nav class="navbar">

    <div class="logo-section">

      <h1><i><strong>Feast</strong></i></h1>
        <!-- <p>Delicious Food Delivered</p> -->

    </div>

    <ul class="nav-links">

        <li>
            <a href="callingRestaurantServe">
                <i class="fa-solid fa-house"></i>
                Home
            </a>
        </li>

        <li>
            <a href="#">
                <i class="fa-solid fa-store"></i>
                Restaurants
            </a>
        </li>

        <li>
            <a href="#">
                <i class="fa-solid fa-tags"></i>
                Offers
            </a>
        </li>
       
        <li>
            <a href="Cart.jsp">
                <i class="fa-solid fa-cart-shopping"></i>
                Cart
            </a>
        </li>

    </ul>

    <div class="profile">

        <i class="fa-regular fa-user"></i>

    </div>

</nav>

<!-- HERO -->

<section class="hero">

    <div class="hero-content">

        <div class="hero-left">

            <h1>
                Good Food,<br>
                <span>Great Moments!</span>
            </h1>

            <p>
                Discover delicious dishes from the best restaurants near you.
            </p>

            <button>
                Order Now
            </button>

        </div>

        <div class="hero-right">

            <img src="images/hero2.jpg"
                 alt="Food Banner">

        </div>

    </div>

</section>

<!-- CATEGORY BAR -->

<section class="category-bar">

    <button>All</button>
    <button>Biryani</button>
    <button>Pizza</button>
    <button>Burger</button>
    <button>Starter</button>
    <button>Dessert</button>
    <button>Beverage</button>

</section>

<!-- MENU ITEMS -->

<div class="menu-container">

<%

List<Menu> menus =
(List<Menu>)request.getAttribute("menuByRestaurant");

if(menus != null && !menus.isEmpty()){

for(Menu m : menus){
	
%>

<div class="food-card">

    <div class="food-image">

        <img src="<%=m.getImagePath()%>"
             alt="<%=m.getItemName()%>">

    </div>

    <div class="food-details">

        <h3>
            <%=m.getItemName()%>
        </h3>

        <p class="category">
            <%=m.getCategory()%>
        </p>

        <p class="description">
            <%=m.getDescription()%>
        </p>

        <div class="food-bottom">

            <span class="price">
                ₹<%=m.getPrice()%>
            </span>
            <form action="CartServlet">
            
            <input type="hidden" name="menuId" value=<%=m.getMenuId() %>>
            <input type="hidden" name="restaurantId" value=<%=m.getRestaurantId() %>>
            <input type="hidden" name="quantity" value="1">
            <input type="hidden" name="action" value="add">
            
            

            <button class="add-btn">
                ADD +
            </button>
            </form>

        </div>

    </div>

</div>

<%
}
}
else{
%>

<h2>No Menu Available</h2>

<%
}
%>

</div>

</body>
</html>
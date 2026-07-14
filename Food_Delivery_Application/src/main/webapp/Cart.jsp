<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.food.Model.Cart"%>
<%@ page import="com.food.Model.CartItems"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Feast Cart</title>

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

<link rel="stylesheet" href="css/cart.css">

</head>

<body>

<!-- NAVBAR -->

<nav class="navbar">

    <div class="logo">
        <h1>Feast</h1>
    </div>

    <ul class="nav-links">

        <li>
            <a href="callingRestaurantServe">Home</a>
        </li>

        <li>
            <a href="Login.jsp">Login</a>
        </li>

        <li>
            <a href="Register.jsp">Sign Up</a>
        </li>

        <li>
            <a href="#">
                <i class="fa-solid fa-user"></i>
            </a>
        </li>

    </ul>

</nav>

<!-- CART SECTION -->

<section class="cart-section">

    <h1>Your Cart</h1>

    <p>Review your selected food items</p>

    <div class="cart-table">

        <div class="cart-header">

            <span>Item</span>
            <span>Price</span>
            <span>Total</span>
            <span>Quantity</span>
            <span></span>

        </div>

<%
int restaurantId=0;

Cart cart=(Cart)session.getAttribute("cart");

double grandTotal=0;

if(cart!=null && !cart.getItems().isEmpty()){

	for(CartItems item : cart.getItems().values())
	{

double total=item.getPrice()*item.getQuantity();

grandTotal+=total;

restaurantId=item.getRestaurantId();

%>

<div class="cart-row">

    <span class="item-name">
        <%=item.getName()%>
    </span>

    <span>
        ₹<%=String.format("%.2f",item.getPrice())%>
    </span>

    <span>
        ₹<%=String.format("%.2f",total)%>
    </span>

    <span class="qty">

        <form action="CartServlet" method="post"> 
        
        <input type="hidden" name="menuId" value=<%=item.getMenuId()%>>
        <input type="hidden" name="restaurantId" value=<%=item.getRestaurantId()%>>
        <input type="hidden" name="action" value="update" >
        
        <%if(item.getQuantity()-1 <=0) { %>
        
        <input type="hidden" name="action" value="delete">
        
        <% } else { %>
        <input type="hidden" name="quantity" value=<%=item.getQuantity()-1%>>
        
        <button class="qnt-btn" type="submit">-</button>
        
        </form>
        <%} %>
        <span>
            <%=item.getQuantity()%>
        </span>
        
        <form action="CartServlet" method="post"> 
        
        <input type="hidden" name="menuId" value=<%=item.getMenuId()%>>
        <input type="hidden" name="restaurantId" value=<%=item.getRestaurantId()%>>
        <input type="hidden" name="action" value="update" >
        <input type="hidden" name="quantity" value=<%=item.getQuantity()+1%>>
        
        <button class="qnt-btn" type="submit">+</button>
        
        </form>

        


    </span>

    <span>

          <form action="CartServlet" method="post"> 
        
        <input type="hidden" name="menuId" value=<%=item.getMenuId()%>>
        <input type="hidden" name="restaurantId" value=<%=item.getRestaurantId()%>>
        <input type="hidden" name="action" value="delete" >
        
        <button class="remove-btn" type="submit">Remove</button>
        
        </form>
          

           

  

    </span>

</div>

<%
}
%>

<div class="grand-total">

    <h2>
        Grand Total
    </h2>

    <h2>
        ₹<%=String.format("%.2f",grandTotal)%>
    </h2>

</div>

<%
}
else{
%>

<h2 class="empty">
    Cart Is Empty
</h2>

<%
}
%>

</div>

<div class="bottom-buttons">

    <a href="menuServlet?restaurantId=<%=restaurantId%>" 
       class="add-more">

        Add More Items

    </a>
    
    <a href="Checkout.jsp"
       class="checkout">

        Proceed To Checkout

    </a>

</div>

</section>

</body>
</html>
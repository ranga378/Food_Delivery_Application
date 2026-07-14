<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="com.food.Model.Cart"%>
<%@ page import="com.food.Model.CartItems"%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Feast Checkout</title>

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

<link rel="stylesheet" href="css/Checkout.css">

</head>

<body>

<!-- NAVBAR -->

<nav class="navbar">

    <div class="logo">
        <h1>Feast</h1>
    </div>

    <ul class="nav-links">

        <li>
            <a href="callingRestaurantServe">
                Home
            </a>
        </li>

        <li>
            <a href="Cart.jsp">
                Cart
            </a>
        </li>

        <li>
            <a href="#">
                <i class="fa-solid fa-user"></i>
            </a>
        </li>

    </ul>

</nav>

<!-- PAGE TITLE -->

<div class="page-title">

    <h1>Checkout</h1>

    <p>
        Complete your order details
    </p>

</div>

<%

Cart cart=(Cart)session.getAttribute("cart");

double subTotal=0;
double deliveryFee=40;
double platformFee=10;

if(cart!=null){

for(CartItems item : cart.getItems().values()){

    subTotal+=item.getTotalPrice();
}
}

double finalAmount=subTotal+deliveryFee+platformFee;

%>

<div class="checkout-container">

    <!-- LEFT SIDE -->

    <div class="checkout-left">

        <h2>Delivery Details</h2>

        <form action="OrderServlet" method="post">

            <input type="text"
                   name="customerName"
                   placeholder="Enter Full Name"
                   required>
            <input type="hidden"
                   name="finalAmount"
                    value=<%=finalAmount%>>

            <input type="text"
                   name="phone"
                   placeholder="Enter Phone Number"
                   required>

            <textarea
                name="address"
                placeholder="Enter Delivery Address"
                required></textarea>

            <select name="paymentMode">

                <option value="COD">
                    Cash On Delivery
                </option>

                <option value="UPI">
                    UPI
                </option>

                <option value="CARD">
                    Card
                </option>

            </select>

            <button class="place-order"
                    type="submit">

                Place Order

            </button>

        </form>

    </div>

    <!-- RIGHT SIDE -->

    <div class="checkout-right">

        <h2>Order Summary</h2>

        <%

        if(cart!=null && !cart.getItems().isEmpty()){

        for(CartItems item : cart.getItems().values()){
        %>

        <div class="order-item">

            <span class="item-name">

                <%=item.getName()%>
                x<%=item.getQuantity()%>

            </span>

            <span class="item-price">

                ₹<%=String.format("%.2f",
                item.getTotalPrice())%>

            </span>

        </div>

        <%
        }
        }
        %>

        <div class="bill">

            <div class="bill-row">

                <span>Subtotal</span>

                <span>
                    ₹<%=String.format("%.2f",subTotal)%>
                </span>

            </div>

            <div class="bill-row">

                <span>Delivery Fee</span>

                <span>
                    ₹<%=deliveryFee%>
                </span>

            </div>

            <div class="bill-row">

                <span>Platform Fee</span>

                <span>
                    ₹<%=platformFee%>
                </span>

            </div>

            <hr>

            <div class="total-row">

                <span>Total</span>

                <span>
                
                    ₹<%=String.format("%.2f",finalAmount)%>
                </span>

            </div>

        </div>

    </div>

</div>

</body>
</html>
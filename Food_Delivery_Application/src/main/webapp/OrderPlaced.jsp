<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%
Integer orderId=(Integer)request.getAttribute("orderId");
Float amount=(Float)request.getAttribute("amount");
String paymentMode=(String)request.getAttribute("paymentMode");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Order Placed</title>

<link rel="stylesheet"
href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css">

<link rel="stylesheet" href="css/orderplaced.css">

</head>

<body>

<div class="success-container">

    <div class="success-card">

        <div class="tick">

            <i class="fa-solid fa-circle-check"></i>

        </div>

        <h1>Order Placed Successfully!</h1>

        <p>
            Your delicious food is on the way.
        </p>

        <div class="order-details">

            <div class="detail">

                <span>Order ID</span>

                <strong>
                    #<%=orderId%>
                </strong>

            </div>

            <div class="detail">

                <span>Payment Mode</span>

                <strong>
                    <%=paymentMode%>
                </strong>

            </div>

            <div class="detail">

                <span>Total Amount</span>

                <strong>
                    ₹<%=String.format("%.2f",amount)%>
                </strong>

            </div>

            <div class="detail">

                <span>Estimated Delivery</span>

                <strong>
                    25 - 30 mins
                </strong>

            </div>

        </div>

        <div class="buttons">

            <a href="callingRestaurantServe"
               class="home-btn">

                Back To Home

            </a>

            <a href="#"
               class="track-btn">

                Track Order

            </a>

        </div>

    </div>

</div>

</body>
</html>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<!DOCTYPE html>
	<html lang="en">

	<head>
		<meta charset="UTF-8">
		<meta name="viewport" content="width=device-width, initial-scale=1.0">
		<title>TastyTap - Checkout</title>

		<style>
			* {
				margin: 0;
				padding: 0;
				box-sizing: border-box;
				font-family: Arial, sans-serif;
			}

			body {
				background: #0d0e10;
				color: white;
				padding: 30px 15px;
			}

			.container {
				max-width: 900px;
				margin: auto;
			}

			h1 {
				color: #ff4747;
				text-align: center;
				margin-bottom: 30px;
			}

			.checkout-box {
				display: grid;
				grid-template-columns: 1fr 1fr;
				gap: 25px;
			}

			.section {
				background: #16181d;
				padding: 25px;
				border-radius: 12px;
				border: 1px solid #262930;
			}

			h2 {
				color: #ff4747;
				margin-bottom: 20px;
				font-size: 21px;
			}

			label {
				display: block;
				margin: 12px 0 7px;
				color: #ccc;
			}

			input,
			textarea,
			select {
				width: 100%;
				padding: 12px;
				border: 1px solid #343840;
				border-radius: 7px;
				background: #262930;
				color: white;
				outline: none;
			}

			textarea {
				resize: none;
				height: 80px;
			}

			.order-item {
				display: flex;
				justify-content: space-between;
				margin: 15px 0;
				color: #ccc;
			}

			.total {
				border-top: 1px solid #343840;
				padding-top: 15px;
				margin-top: 15px;
				font-size: 18px;
				font-weight: bold;
				color: white;
			}

			.checkout-btn {
				width: 100%;
				padding: 14px;
				margin-top: 25px;
				background: #ff4747;
				border: none;
				border-radius: 7px;
				color: white;
				font-size: 17px;
				font-weight: bold;
				cursor: pointer;
			}

			.checkout-btn:hover {
				background: #e63737;
			}

			.back-link {
				display: block;
				text-align: center;
				margin-top: 20px;
				color: #28c76f;
				text-decoration: none;
			}

			@media (max-width: 650px) {
				.checkout-box {
					grid-template-columns: 1fr;
				}
			}
		</style>
	</head>

	<body>

		<div class="container">

			<h1>🍔 TastyTap Checkout</h1>

			<form action="checkOut" method="post">

				<div class="checkout-box">

					<!-- Customer Details -->
					<div class="section">

						<h2>Delivery Details</h2>

						<label>Full Name</label>
						<input type="text" name="fullName" placeholder="Enter your name" required>

						<label>Mobile Number</label>
						<input type="tel" name="phone" placeholder="Enter mobile number" pattern="[0-9]{10}" required>

						<label>Email Address</label>
						<input type="email" name="email" placeholder="Enter email address" required>

						<label>Delivery Address</label>
						<textarea name="address" placeholder="Enter your complete address" required></textarea>

						<label>Delivery Instructions</label>
						<textarea name="instructions" placeholder="Any special instructions?"></textarea>

					</div>

					<!-- Order Summary -->
					<div class="section">

						<h2>Order Summary</h2>

						<div class="order-item">
							<span>Pizza x 2</span>
							<span>₹398</span>
						</div>

						<div class="order-item">
							<span>Burger x 1</span>
							<span>₹149</span>
						</div>

						<div class="order-item">
							<span>Delivery Fee</span>
							<span>₹30</span>
						</div>

						<div class="order-item">
							<span>Tax</span>
							<span>₹25</span>
						</div>

						<div class="order-item total">
							<span>Total Amount</span>
							<span>₹602</span>
						</div>

						<h2 style="margin-top: 30px;">Payment Method</h2>

						<label>Select Payment</label>
						<select name="paymentMethod" required>
							<option value="">Choose Payment Method</option>
							<option value="COD">Cash on Delivery</option>
							<option value="UPI">UPI</option>
							<option value="CARD">Credit / Debit Card</option>
							<option value="NET_BANKING">Net Banking</option>
						</select>

						<button type="submit" class="checkout-btn">
							Place Order
						</button>

						<a href="cart.jsp" class="back-link">
							← Back to Cart
						</a>

					</div>

				</div>

			</form>

		</div>

	</body>

	</html>
<%@page import="com.Tap.Model.CartItem" %>
	<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
		<%@ page import="com.Tap.Model.Cart , com.Tap.Model.Menu" %>
			<!DOCTYPE html>
			<html lang="en">

			<head>
				<meta charset="UTF-8">
				<meta name="viewport" content="width=device-width, initial-scale=1.0">

				<title>TastyTap - My Cart</title>

				<style>
					/* GENERAL STYLING */
					* {
						margin: 0;
						padding: 0;
						box-sizing: border-box;
						font-family: Arial, sans-serif;
					}

					body {
						background: #0d0e10;
						color: #ffffff;
					}

					/* HEADER */
					header {
						background: #16181d;
						padding: 20px 8%;
						display: flex;
						justify-content: space-between;
						align-items: center;
						border-bottom: 1px solid #262930;
					}

					.logo {
						font-size: 28px;
						font-weight: bold;
						color: #ffffff;
					}

					.logo span {
						color: #22C55E;
					}

					nav a {
						color: #ffffff;
						text-decoration: none;
						margin-left: 25px;
						font-size: 15px;
					}

					nav a:hover {
						color: #22C55E;
					}

					/* MAIN CONTAINER */
					.container {
						width: 85%;
						margin: 40px auto;
					}

					.page-title {
						font-size: 28px;
						margin-bottom: 10px;
					}

					.subtitle {
						color: #999999;
						margin-bottom: 30px;
					}

					/* CART LAYOUT */
					.cart-layout {
						display: flex;
						gap: 25px;
						align-items: flex-start;
					}

					/* CART ITEMS */
					.cart-items {
						flex: 2;
					}

					.cart-item {
						display: flex;
						align-items: center;
						gap: 20px;
						background: #16181d;
						padding: 20px;
						margin-bottom: 18px;
						border: 1px solid #262930;
						border-radius: 12px;
						transition: 0.3s;
					}

					.cart-item:hover {
						border-color: #22C55E;
					}

					.cart-item img {
						width: 120px;
						height: 110px;
						object-fit: cover;
						border-radius: 10px;
					}

					.item-details {
						flex: 1;
					}

					.item-details h3 {
						font-size: 19px;
						margin-bottom: 10px;
					}

					.item-details p {
						color: #aaaaaa;
						font-size: 14px;
					}

					.price {
						color: #ffffff !important;
						font-size: 18px !important;
						font-weight: bold;
						margin-top: 10px;
					}

					/* QUANTITY BUTTONS */
					.quantity {
						display: flex;
						align-items: center;
						margin-top: 15px;
						gap: 12px;
					}

					.quantity button {
						background: #262930;
						color: #ffffff;
						border: none;
						padding: 7px 12px;
						border-radius: 5px;
						cursor: pointer;
						font-size: 16px;
					}

					.quantity button:hover {
						background: #22C55E;
					}

					.quantity span {
						font-size: 16px;
					}

					/* REMOVE BUTTON */
					.remove {
						background: transparent;
						color: #FF5722;
						border: none;
						cursor: pointer;
						font-size: 14px;
					}

					.remove:hover {
						color: #ff8560;
					}

					/* ORDER SUMMARY */
					.summary {
						flex: 1;
						background: #16181d;
						padding: 25px;
						border: 1px solid #262930;
						border-radius: 12px;
					}

					.summary h3 {
						font-size: 21px;
						margin-bottom: 25px;
					}

					.summary-row {
						display: flex;
						justify-content: space-between;
						margin: 18px 0;
						color: #b5b5b5;
						font-size: 15px;
					}

					.total {
						border-top: 1px solid #262930;
						padding-top: 20px;
						color: #22C55E;
						font-size: 19px;
						font-weight: bold;
					}

					/* CHECKOUT BUTTON */
					.checkout {
						width: 100%;
						padding: 14px;
						margin-top: 20px;
						background: #22C55E;
						color: #ffffff;
						border: none;
						border-radius: 8px;
						font-size: 16px;
						font-weight: bold;
						cursor: pointer;
						transition: 0.3s;
					}

					.checkout:hover {
						background: #e64a19;
					}

					/* CONTINUE SHOPPING */
					.continue {
						display: inline-block;
						margin-top: 25px;
						color: #22C55E;
						text-decoration: none;
						font-size: 15px;
					}

					.continue:hover {
						color: #ffffff;
					}

					/* RESPONSIVE DESIGN */
					@media (max-width : 768px) {
						header {
							flex-direction: column;
							gap: 15px;
						}

						nav a {
							margin: 0 8px;
						}

						.container {
							width: 92%;
						}

						.cart-layout {
							flex-direction: column;
						}

						.cart-items,
						.summary {
							width: 100%;
						}

						.cart-item {
							flex-wrap: wrap;
						}

						.cart-item img {
							width: 90px;
							height: 90px;
						}
					}
				</style>
			</head>

			<body>

				<!-- HEADER -->

				<header>

					<div class="logo">
						Tasty<span>Tap</span>
					</div>

					<nav>
						<a href="rest">Home</a> <a href="rest#restaurants">Restaurants</a> <a href="cart.jsp">Cart
							🛒</a>
					</nav>

				</header>


				<!-- MAIN CONTENT -->

				<!-- MAIN CONTENT -->
				<div class="container">

					<h2 class="page-title">My Cart 🛒</h2>
					<p class="subtitle">Review your delicious items before checkout.</p>

					<% Cart cart=(Cart) session.getAttribute("cart"); Integer restaurantId=(Integer)
						session.getAttribute("restaurantId"); double subtotal=0; double deliveryFee=30; double tax=20;
						double total=0; if (cart !=null && !cart.getItems().isEmpty()) { // Calculate subtotal for
						(CartItem item : cart.getItems().values()) { subtotal +=item.getTotalPrice(); } total=subtotal +
						deliveryFee + tax; %>

						<div class="cart-layout">

							<!-- CART ITEMS SECTION -->
							<div class="cart-items">

								<% for (CartItem item : cart.getItems().values()) { %>

									<div class="cart-item">



										<div class="item-details">

											<h3>
												<%= item.getName() %>
											</h3>

											<p>Fresh and delicious food</p>

											<p class="price">
												₹<%= item.getPrice() %>
											</p>

											<!-- QUANTITY BUTTONS -->
											<div class="quantity">

												<!-- DECREASE QUANTITY -->
												<form action="<%=request.getContextPath()%>/cartServlet" method="post">

													<input type="hidden" name="action" value="update">

													<input type="hidden" name="menuId" value="<%=item.getMenuId()%>">

													<input type="hidden" name="restaurantId" value="<%=restaurantId%>">

													<input type="hidden" name="qty" value="<%=item.getQty() - 1%>">

													<button type="submit" <%=item.getQty() <=1 ? "disabled" : "" %>>
														−
													</button>

												</form>

												<span>
													<%= item.getQty() %>
												</span>

												<!-- INCREASE QUANTITY -->

												<form action="<%=request.getContextPath()%>/cartServlet" method="post">

													<input type="hidden" name="action" value="update">

													<input type="hidden" name="menuId" value="<%=item.getMenuId()%>">

													<input type="hidden" name="restaurantId" value="<%=restaurantId%>">

													<input type="hidden" name="qty" value="<%=item.getQty() + 1%>">

													<button type="submit">+</button>

												</form>

											</div>

											<p class="price">
												Item Total: ₹<%= item.getTotalPrice() %>
											</p>

										</div>

										<!-- REMOVE ITEM -->
										<form action="<%= request.getContextPath() %>/cartServlet" method="post">

											<input type="hidden" name="action" value="remove">
											<input type="hidden" name="menuId" value="<%= item.getMenuId() %>">
											<input type="hidden" name="restaurantId" value="<%= restaurantId %>">

											<button type="submit" class="remove">
												Remove
											</button>

										</form>

									</div>

									<% } %>

										<!-- CONTINUE SHOPPING -->
										<a href="menu?restaurantId=<%= restaurantId %>" class="continue">
											← Continue Shopping
										</a>

							</div>

							<!-- ORDER SUMMARY SECTION -->
							<div class="summary">

								<h3>Order Summary</h3>

								<div class="summary-row">
									<span>Subtotal</span>
									<span>₹<%= subtotal %></span>
								</div>

								<div class="summary-row">
									<span>Delivery Fee</span>
									<span>₹<%= deliveryFee %></span>
								</div>

								<div class="summary-row">
									<span>Tax</span>
									<span>₹<%= tax %></span>
								</div>

								<div class="summary-row total">
									<span>Total Amount</span>
									<span>₹<%= total %></span>
								</div>

								<form action="checkout.jsp" method="get">
									<button type="submit" class="checkout">
										Proceed to Checkout →
									</button>
								</form>

							</div>

						</div>

						<% } else { %>

							<!-- EMPTY CART -->
							<div style="text-align:center; padding:50px;">

								<h2>Your cart is empty!</h2>

								<p style="color:#aaaaaa; margin-top:10px;">
									Add some delicious food to get started.
								</p>

								<a href="rest#restaurants" class="continue">
									Browse Restaurants
								</a>

							</div>

							<% } %>

				</div>

			</body>

			</html>
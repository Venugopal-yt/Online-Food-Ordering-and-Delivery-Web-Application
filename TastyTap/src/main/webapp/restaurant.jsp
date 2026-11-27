<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>


	<%@ page import="java.util.List, com.Tap.Model.Restaurant" %>
		<!DOCTYPE html>
		<html lang="en">

		<head>
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">
			<title>TastyTap | Food Delivery</title>

			<style>
				* {
					margin: 0;
					padding: 0;
					box-sizing: border-box;
					font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
				}

				body {
					background-color: #0c0e0d;
					color: #e2e8f0;
					line-height: 1.6;
				}

				/* Navigation bar */
				header {
					background-color: #121614;
					border-bottom: 1px solid #1e2621;
					padding: 20px 7%;
					display: flex;
					justify-content: space-between;
					align-items: center;
					flex-wrap: wrap;
					gap: 15px;
					position: sticky;
					top: 0;
					z-index: 1000;
				}

				.logo {
					color: #ffffff;
					font-size: 28px;
					font-weight: 800;
					letter-spacing: 0.5px;
				}

				.logo span {
					color: #ff334b;
					/* Aesthetic red touch */
				}

				nav {
					display: flex;
					align-items: center;
					gap: 30px;
					flex-wrap: wrap;
				}

				nav a {
					text-decoration: none;
					color: #b0bec5;
					font-size: 15px;
					font-weight: 500;
					transition: color 0.3s ease;
				}

				nav a:hover {
					color: #00e676;
				}

				nav .signup {
					background-color: #ff334b;
					padding: 10px 22px;
					border-radius: 8px;
					color: #ffffff;
					font-weight: 700;
					transition: all 0.3s ease;
					box-shadow: 0 4px 15px rgba(255, 51, 75, 0.25);
				}

				nav .signup:hover {
					background-color: #e0243b;
					transform: translateY(-1px);
				}

				/* Hero section */
				.hero {
					background: linear-gradient(135deg, #151012 0%, #0c0e0d 100%);
					padding: 70px 7%;
					display: flex;
					justify-content: space-between;
					align-items: center;
					gap: 40px;
					flex-wrap: wrap;
					border-bottom: 1px solid #1e2621;
				}

				.hero-content {
					max-width: 600px;
				}

				.hero h1 {
					font-size: 46px;
					font-weight: 800;
					line-height: 1.2;
					margin-bottom: 20px;
					color: #ffffff;
				}

				.hero h1 span {
					color: #00e676;
					text-shadow: 0 0 25px rgba(0, 230, 118, 0.2);
				}

				.hero p {
					color: #94a3b8;
					font-size: 17px;
					margin-bottom: 30px;
				}

				.hero-btn {
					display: inline-block;
					background-color: #00e676;
					color: #0c0e0d;
					text-decoration: none;
					padding: 14px 28px;
					border-radius: 8px;
					font-weight: 700;
					transition: all 0.3s ease;
				}

				.hero-btn:hover {
					background-color: #00c853;
					box-shadow: 0 5px 20px rgba(0, 230, 118, 0.3);
					transform: translateY(-2px);
				}

				.hero-badge {
					background: #151a17;
					border: 1px solid #233028;
					border-radius: 16px;
					padding: 35px;
					text-align: center;
					min-width: 240px;
					box-shadow: 0 15px 35px rgba(0, 0, 0, 0.5);
					position: relative;
					overflow: hidden;
				}

				.hero-badge::before {
					content: '';
					position: absolute;
					top: 0;
					left: 0;
					width: 100%;
					height: 4px;
					background: linear-gradient(90deg, #ff334b, #00e676);
				}

				.hero-badge .food-icon {
					font-size: 55px;
					margin-bottom: 12px;
				}

				.hero-badge h3 {
					margin-bottom: 8px;
					color: #ffffff;
					font-size: 20px;
				}

				.hero-badge p {
					color: #94a3b8;
					margin: 0;
					font-size: 13px;
				}

				/* Search section */
				.search-section {
					padding: 30px 7%;
					background-color: #121614;
				}

				.search-box {
					display: block;
					width: 100%;
					max-width: 700px;
					margin: auto;
					padding: 16px 22px;
					border: 1px solid #222d27;
					border-radius: 12px;
					outline: none;
					font-size: 15px;
					background-color: #181f1b;
					color: #ffffff;
					transition: all 0.3s ease;
				}

				.search-box::placeholder {
					color: #64748b;
				}

				.search-box:focus {
					border-color: #ff334b;
					box-shadow: 0 0 0 3px rgba(255, 51, 75, 0.15);
				}

				/* Restaurant section */
				.restaurants {
					padding: 60px 7%;
				}

				.section-heading {
					display: flex;
					justify-content: space-between;
					align-items: center;
					flex-wrap: wrap;
					gap: 12px;
					margin-bottom: 35px;
				}

				.section-heading h2 {
					font-size: 28px;
					color: #ffffff;
					font-weight: 700;
				}

				.section-heading h2 span {
					color: #ff334b;
				}

				.section-heading p {
					color: #00e676;
					font-size: 14px;
					font-weight: 600;
				}

				.restaurant-container {
					display: grid;
					grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
					gap: 25px;
				}

				.restaurant-card {
					background-color: #151a17;
					border-radius: 14px;
					overflow: hidden;
					border: 1px solid #212c26;
					transition: all 0.3s ease;
				}

				.restaurant-card:hover {
					transform: translateY(-6px);
					border-color: #00e676;
					box-shadow: 0 10px 30px rgba(0, 230, 118, 0.08);
				}

				.image-container {
					position: relative;
				}

				.restaurant-card img {
					display: block;
					width: 100%;
					height: 190px;
					object-fit: cover;
					filter: brightness(0.9);
					transition: filter 0.3s;
				}

				.restaurant-card:hover img {
					filter: brightness(1);
				}

				.food-label {
					position: absolute;
					top: 14px;
					left: 14px;
					background-color: #ff334b;
					/* Red accent tag */
					color: #ffffff;
					padding: 6px 12px;
					border-radius: 20px;
					font-size: 11px;
					font-weight: 800;
					letter-spacing: 0.5px;
					box-shadow: 0 4px 10px rgba(0, 0, 0, 0.3);
				}

				.restaurant-info {
					padding: 20px;
				}

				.restaurant-info h3 {
					font-size: 19px;
					margin-bottom: 8px;
					color: #ffffff;
				}

				.restaurant-info .cuisine {
					color: #8c9ea6;
					font-size: 13px;
					margin-bottom: 16px;
				}

				.restaurant-details {
					display: flex;
					justify-content: space-between;
					align-items: center;
					gap: 8px;
					margin-bottom: 20px;
					font-size: 13px;
				}

				.rating {
					color: #00e676;
					background-color: rgba(0, 230, 118, 0.1);
					padding: 6px 10px;
					border-radius: 6px;
					font-weight: 700;
					border: 1px solid rgba(0, 230, 118, 0.2);
				}

				.delivery-time {
					color: #94a3b8;
				}

				.order-btn {
					display: block;
					text-align: center;
					background-color: #1e2621;
					color: #00e676;
					text-decoration: none;
					padding: 12px;
					border-radius: 8px;
					font-size: 13px;
					font-weight: 700;
					border: 1px solid #2a3830;
					transition: all 0.3s ease;
				}

				.order-btn:hover {
					background-color: #00e676;
					color: #0c0e0d;
					border-color: #00e676;
				}

				/* Benefits section */
				.benefits {
					background-color: #121614;
					border-top: 1px solid #1e2621;
					border-bottom: 1px solid #1e2621;
					padding: 40px 7%;
					display: flex;
					justify-content: space-around;
					align-items: center;
					gap: 25px;
					flex-wrap: wrap;
					text-align: center;
				}

				.benefit h3 {
					color: #ff334b;
					margin-bottom: 6px;
					font-size: 16px;
				}

				.benefit p {
					color: #8c9ea6;
					font-size: 13px;
				}

				/* Footer */
				footer {
					background-color: #0c0e0d;
					color: #64748b;
					padding: 35px 7%;
					text-align: center;
					line-height: 2;
				}

				footer h2 {
					color: #ffffff;
					margin-bottom: 6px;
					font-size: 22px;
				}

				footer h2 span {
					color: #ff334b;
				}

				footer p {
					font-size: 13px;
				}

				/* Responsive design */
				@media (max-width : 700px) {
					header {
						justify-content: center;
					}

					nav {
						justify-content: center;
						gap: 16px;
					}

					.hero {
						text-align: center;
						justify-content: center;
						padding: 45px 5%;
					}

					.hero h1 {
						font-size: 32px;
					}

					.hero-badge {
						width: 100%;
						max-width: 280px;
						margin: auto;
					}
				}
			</style>
		</head>

		<body>

			<!-- Navigation bar -->
			<header>
				<div class="logo">
					Tasty<span>Tap.</span>
				</div>

				<nav>
					<a href="rest">🏠︎</a> <a href="restaurantServlet">Restaurants</a>
					<a href="profile.jsp">Profile</a>
					<% if (session.getAttribute("user")==null) { %>

						<a href="login.html">Login</a>
						<a href="register.html" class="signup">Sign Up</a>

						<% } else { %>

							<a href="cart.jsp">🛒 Cart</a>
							<a href="logout" class="signup">Logout</a>

							<% } %>
				</nav>
			</header>

			<!-- Hero section -->
			<section class="hero">
				<div class="hero-content">
					<h1>
						Good Food.<br> Great Mood.<br> <span>Delivered
							Fresh.</span>
					</h1>

					<p>Your favourite meals, from the best restaurants in town,
						delivered straight to your doorstep.</p>

					<a href="#restaurants" class="hero-btn"> Explore Restaurants → </a>
				</div>

				<div class="hero-badge">
					<div class="food-icon">🚀</div>
					<h3>Cravings? Sorted!</h3>
					<p>Lightning fast delivery to your door.</p>
				</div>
			</section>

			<!-- Search bar -->
			<section class="search-section">
				<input type="text" class="search-box" placeholder="🔍  Search restaurants, biryani, pizza, burgers...">
			</section>

			<!-- Restaurant cards -->
			<section class="restaurants" id="restaurants">

				<div class="section-heading">
					<h2>
						Popular <span>Restaurants</span>
					</h2>
					<p>Fresh picks, curated for you ✦</p>
				</div>

				<div class="restaurant-container">

					<% List<Restaurant> list = (List<Restaurant>) request.getAttribute("ar");
							for (Restaurant restaurant : list) {
							%>



							<div class="restaurant-card">
								<div class="image-container">
									<img src=<%=restaurant.getImagepath() %>
									alt="Sandwich"> <span class="food-label">QUICK BITES</span>
								</div>
								<div class="restaurant-info">

									<h3>
										<%= restaurant.getName() %>
									</h3>

									<div class="restaurant-details">
										<span class="rating">
											★ <%= restaurant.getRating() %>
										</span>

										<span class="delivery-time">
											<%= restaurant.getDeliveryTime() %> mins
										</span>
									</div>

									<p class="cuisine">
										<%= restaurant.getCuisineType() %>
									</p>

									<p class="address">
										<%= restaurant.getAddress() %>
									</p>

									<a href="menu?restaurantId=<%= restaurant.getRestaurantID() %>" class="order-btn">
										Explore Menu
									</a>

								</div>
							</div>
							<% } %>





				</div>
			</section>

			<!-- Benefits -->
			<section class="benefits">
				<div class="benefit">
					<h3>⚡ Quick Delivery</h3>
					<p>Hot & fresh meals, right on time.</p>
				</div>

				<div class="benefit">
					<h3>🌿 Premium Quality</h3>
					<p>Hand-picked restaurants near you.</p>
				</div>

				<div class="benefit">
					<h3>💚 Secure Checkout</h3>
					<p>Fast and safe ordering experience.</p>
				</div>
			</section>

			<!-- Footer -->
			<footer>
				<h2>
					Tasty<span>Tap.</span>
				</h2>
				<p>Bringing your favourite food closer to you.</p>
				<p>© 2026 TastyTap. All rights reserved.</p>
			</footer>

		</body>

		</html>
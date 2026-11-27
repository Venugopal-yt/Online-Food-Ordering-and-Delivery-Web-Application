<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ page import="java.util.List, com.Tap.Model.Menu, com.Tap.Model.Restaurant" %>
		<!DOCTYPE html>
		<html lang="en">

		<head>
			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">
			<title>Food Delivery Menu</title>
			<!-- Google Fonts -->
			<link rel="preconnect" href="https://fonts.googleapis.com">
			<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
			<link
				href="https://fonts.googleapis.com/css2?family=Plus+Jakarta+Sans:wght@400;500;600;700;800&display=swap"
				rel="stylesheet">

			<style>
				/* Base Reset & TastyTap Color Theme Variables */
				:root {
					--bg-color: #0d0e10;
					--card-bg: #16181d;
					--card-border: #262930;
					--input-bg: #15171c;
					--text-primary: #ffffff;
					--text-secondary: #9ca3af;
					--accent-green: #00e676;
					--accent-green-hover: #00c865;
					--accent-red: #ff3b5c;
					--accent-red-bg: rgba(255, 59, 92, 0.12);
				}

				* {
					box-sizing: border-box;
					margin: 0;
					padding: 0;
					font-family: 'Plus Jakarta Sans', sans-serif;
					-webkit-tap-highlight-color: transparent;
				}

				body {
					background-color: var(--bg-color);
					color: var(--text-primary);
					padding: 28px 20px;
					max-width: 1100px;
					margin: 0 auto;
					min-height: 100vh;
				}

				/* Search Bar Section */
				.search-container {
					position: relative;
					margin-bottom: 20px;
				}

				.search-icon {
					position: absolute;
					left: 18px;
					top: 50%;
					transform: translateY(-50%);
					width: 20px;
					height: 20px;
					fill: var(--accent-green);
					pointer-events: none;
				}

				.search-input {
					width: 100%;
					padding: 16px 20px 16px 52px;
					font-size: 15px;
					border-radius: 14px;
					border: 1px solid var(--card-border);
					background-color: var(--input-bg);
					color: var(--text-primary);
					outline: none;
					box-shadow: 0 4px 16px rgba(0, 0, 0, 0.2);
					transition: all 0.25s ease;
				}

				.search-input::placeholder {
					color: #6b7280;
				}

				.search-input:focus {
					border-color: var(--accent-green);
					box-shadow: 0 0 0 3px rgba(0, 230, 118, 0.2);
				}

				/* Category Filter Pills */
				.categories-wrapper {
					display: flex;
					gap: 12px;
					overflow-x: auto;
					padding-bottom: 10px;
					margin-bottom: 32px;
					scrollbar-width: none;
					/* Firefox */
				}

				.categories-wrapper::-webkit-scrollbar {
					display: none;
					/* Chrome, Safari, Edge */
				}

				.category-tab {
					padding: 10px 22px;
					font-size: 14px;
					font-weight: 600;
					border-radius: 30px;
					border: 1px solid var(--card-border);
					background-color: var(--card-bg);
					color: var(--text-secondary);
					cursor: pointer;
					white-space: nowrap;
					transition: all 0.2s ease;
				}

				.category-tab:hover {
					border-color: #3b404d;
					color: var(--text-primary);
				}

				.category-tab.active {
					background-color: var(--accent-green);
					color: #000000;
					border-color: var(--accent-green);
					font-weight: 700;
					box-shadow: 0 4px 14px rgba(0, 230, 118, 0.25);
				}

				/* Menu Grid */
				.menu-grid {
					display: grid;
					grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
					gap: 24px;
				}

				/* Food Card */
				.food-card {
					background-color: var(--card-bg);
					border-radius: 18px;
					border: 1px solid var(--card-border);
					overflow: hidden;
					display: flex;
					flex-direction: column;
					transition: transform 0.25s ease, box-shadow 0.25s ease, border-color 0.25s ease;
				}

				.food-card:hover {
					transform: translateY(-4px);
					border-color: #383c47;
					box-shadow: 0 12px 28px rgba(0, 0, 0, 0.45);
				}

				.card-img-wrapper {
					width: 100%;
					height: 190px;
					background-color: #1e2127;
					overflow: hidden;
					position: relative;
				}

				.card-img {
					width: 100%;
					height: 100%;
					object-fit: cover;
					transition: transform 0.3s ease;
				}

				.food-card:hover .card-img {
					transform: scale(1.04);
				}

				.badge-red {
					position: absolute;
					top: 12px;
					left: 12px;
					background-color: var(--accent-red);
					color: #ffffff;
					font-size: 11px;
					font-weight: 700;
					padding: 4px 10px;
					border-radius: 6px;
					text-transform: uppercase;
					letter-spacing: 0.5px;
					box-shadow: 0 2px 8px rgba(255, 59, 92, 0.4);
				}

				.rating-tag {
					position: absolute;
					bottom: 12px;
					right: 12px;
					background: rgba(13, 14, 16, 0.82);
					backdrop-filter: blur(8px);
					color: #ffca28;
					font-size: 12px;
					font-weight: 700;
					padding: 4px 10px;
					border-radius: 20px;
					display: flex;
					align-items: center;
					gap: 4px;
					border: 1px solid rgba(255, 255, 255, 0.1);
				}

				.card-body {
					padding: 20px;
					display: flex;
					flex-direction: column;
					flex-grow: 1;
				}

				.card-header {
					display: flex;
					justify-content: space-between;
					align-items: flex-start;
					margin-bottom: 8px;
				}

				.card-title {
					font-size: 17px;
					font-weight: 700;
					color: var(--text-primary);
				}

				.card-price {
					font-size: 18px;
					font-weight: 800;
					color: var(--accent-green);
					margin-left: 10px;
				}

				.card-desc {
					font-size: 13px;
					color: var(--text-secondary);
					line-height: 1.5;
					margin-bottom: 20px;
					flex-grow: 1;
				}

				.card-footer {
					display: flex;
					justify-content: space-between;
					align-items: center;
					padding-top: 12px;
					border-top: 1px solid rgba(255, 255, 255, 0.05);
				}

				.category-badge {
					font-size: 11px;
					font-weight: 700;
					text-transform: uppercase;
					letter-spacing: 0.5px;
					color: var(--accent-red);
					background-color: var(--accent-red-bg);
					padding: 5px 12px;
					border-radius: 8px;
				}

				.add-btn {
					background-color: var(--accent-green);
					color: #000000;
					border: none;
					padding: 10px 18px;
					border-radius: 10px;
					font-size: 13px;
					font-weight: 700;
					cursor: pointer;
					transition: all 0.2s ease;
					display: flex;
					align-items: center;
					gap: 6px;
				}

				.add-btn:hover {
					background-color: var(--accent-green-hover);
					transform: scale(1.03);
					box-shadow: 0 4px 12px rgba(0, 230, 118, 0.3);

				}

				.restaurant-name {
					position: absolute;
					top: 25px;
					right: 30px;
					color: var(--accent-green);
					font-size: 20px;
					font-weight: 800;
					background: var(--card-bg);
					border: 1px solid var(--card-border);
					padding: 10px 18px;
					border-radius: 10px;
				}

				/* Empty State */
				.empty-state {
					display: none;
					text-align: center;
					padding: 70px 20px;
					color: var(--text-secondary);
					grid-column: 1/-1;
				}

				.empty-state h3 {
					font-size: 20px;
					font-weight: 700;
					color: var(--text-primary);
					margin-bottom: 8px;
				}
			</style>
		</head>

		<body>

			<!-- Search Bar -->
			<div class="search-container">
				<svg class="search-icon" viewBox="0 0 24 24">
					<path
						d="M10 2a8 8 0 016.32 12.906l4.387 4.387a1 1 0 01-1.414 1.414l-4.387-4.387A8 8 0 1110 2zm0 2a6 6 0 100 12 6 6 0 000-12z" />
				</svg>
				<input type="text" id="searchInput" class="search-input"
					placeholder="Search restaurants, biryani, pizza, burgers..." oninput="filterMenu()">
			</div>

			<!-- Category Filter Tabs -->

			<% Restaurant restaurant=(Restaurant) request.getAttribute("restaurant"); %>
				<div class="restaurant-name">
					<%= restaurant !=null ? restaurant.getName() : "Restaurant" %>
				</div>

				<!-- Menu Cards Grid -->
				<div class="menu-grid" id="menuGrid">

					<% List<Menu> fullMenu = (List<Menu>) request.getAttribute("fullMenu");

							for (Menu menu : fullMenu) {
							%>
							<div class="food-card" data-category="Burgers" data-name="classic cheeseburger">
								<div class="card-img-wrapper">
									<span class="badge-red">Popular</span> <span class="rating-tag">★</span>
									<img src=<%=menu.getImagePath()%> alt="Classic Cheeseburger"
									class="card-img">
								</div>
								<div class="card-body">
									<div class="card-header">
										<h3 class="card-title">
											<%=menu.getItemName()%>
										</h3>
										<span class="card-price">₹<%=menu.getPrice()%></span>
									</div>
									<p class="card-desc">
										<%=menu.getDescription()%>
									</p>
									<div class="card-footer">
										<span class="category-badge">
											<%=menu.getCategory()%>>
										</span>


										<form action="cartServlet" method="post">
											<input type=hidden name=menuId value=<%=menu.getMenuID()%>>
											<input type=hidden name=restaurantId value=<%=menu.getRestaurantID()%>>
											<input type="hidden" name="qty" value="1">
											<input type=hidden name=action value=add>
											<input type="submit" value="Add to Cart" class="add-btn">

										</form>
									</div>
								</div>
							</div>
							<% } %>




								<!-- Empty State Message -->
								<div class="empty-state" id="emptyState">
									<h3>No items matched your search</h3>
									<p>Try searching for pizza, burgers, ramen or select a category
										above.</p>
								</div>

				</div>

				<!-- Filtering Logic -->
				<script>
					let currentCategory = 'All';

					function selectCategory(tabElement, category) {
						document.querySelectorAll('.category-tab').forEach(tab => tab.classList.remove('active'));
						tabElement.classList.add('active');

						currentCategory = category;
						filterMenu();
					}

					function filterMenu() {
						const query = document.getElementById('searchInput').value.trim().toLowerCase();
						const cards = document.querySelectorAll('.food-card');
						let visibleCount = 0;

						cards.forEach(card => {
							const categoryMatch = currentCategory === 'All' || card.dataset.category === currentCategory;
							const nameMatch = card.dataset.name.includes(query) || card.querySelector('.card-desc').textContent.toLowerCase().includes(query);

							if (categoryMatch && nameMatch) {
								card.style.display = 'flex';
								visibleCount++;
							} else {
								card.style.display = 'none';
							}
						});

						const emptyState = document.getElementById('emptyState');
						emptyState.style.display = visibleCount === 0 ? 'block' : 'none';
					}
				</script>
		</body>

		</html>
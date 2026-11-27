<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<%@ page import="com.Tap.Model.User" %>

		<% User user=(User) session.getAttribute("user"); if (user==null) { response.sendRedirect("login.html"); return;
			} String userName=user.getUserName()==null ? "Customer" : user.getUserName(); String
			email=user.getEmail()==null ? "Not provided" : user.getEmail(); String address=user.getAddress()==null
			? "Add your delivery address" : user.getAddress(); String initial=userName.isEmpty() ? "C" :
			userName.substring(0, 1).toUpperCase(); %>

			<!DOCTYPE html>
			<html>

			<head>
				<meta charset="UTF-8">
				<meta name="viewport" content="width=device-width, initial-scale=1.0">
				<title>My Account - TastyTap</title>

				<style>
					* {
						margin: 0;
						padding: 0;
						box-sizing: border-box;
					}

					body {
						font-family: Arial, sans-serif;
						background: #0d0e10;
						color: white;
					}

					/* Navbar */
					.navbar {
						background: #16181d;
						padding: 18px 8%;
						display: flex;
						justify-content: space-between;
						align-items: center;
					}

					.logo {
						font-size: 25px;
						font-weight: bold;
						color: #32cd72;
					}

					.navbar a {
						color: white;
						text-decoration: none;
						margin-left: 20px;
					}

					/* Main container */
					.container {
						max-width: 950px;
						margin: 45px auto;
						padding: 20px;
					}

					.page-title {
						font-size: 28px;
						margin-bottom: 25px;
					}

					/* Profile header */
					.profile-header {
						background: #16181d;
						border: 1px solid #292d33;
						padding: 30px;
						border-radius: 14px;
						display: flex;
						align-items: center;
						gap: 22px;
						margin-bottom: 25px;
					}

					.avatar {
						width: 85px;
						height: 85px;
						background: #32cd72;
						color: #0d0e10;
						border-radius: 50%;
						display: flex;
						align-items: center;
						justify-content: center;
						font-size: 35px;
						font-weight: bold;
					}

					.profile-header h2 {
						margin-bottom: 8px;
					}

					.profile-header p {
						color: #aaa;
					}

					/* Cards */
					.section {
						background: #16181d;
						border: 1px solid #292d33;
						padding: 25px;
						border-radius: 14px;
						margin-bottom: 22px;
					}

					.section h3 {
						color: #32cd72;
						margin-bottom: 20px;
					}

					.info-row {
						padding: 14px 0;
						border-bottom: 1px solid #292d33;
					}

					.info-row:last-child {
						border-bottom: none;
					}

					.info-row label {
						display: block;
						color: #999;
						font-size: 13px;
						margin-bottom: 7px;
					}

					.info-row p {
						font-size: 16px;
						overflow-wrap: anywhere;
					}

					/* Quick links */
					.menu-links {
						display: grid;
						grid-template-columns: repeat(2, 1fr);
						gap: 15px;
					}

					.menu-card {
						background: #262930;
						padding: 20px;
						border-radius: 10px;
						text-decoration: none;
						color: white;
						transition: 0.3s;
					}

					.menu-card:hover {
						background: #323840;
						transform: translateY(-3px);
					}

					.menu-card span {
						display: block;
						color: #32cd72;
						font-size: 23px;
						margin-bottom: 10px;
					}

					.menu-card p {
						color: #aaa;
						font-size: 13px;
						margin-top: 6px;
					}

					/* Buttons */
					.buttons {
						display: flex;
						gap: 15px;
						margin-top: 25px;
					}

					.btn {
						padding: 13px 25px;
						border-radius: 8px;
						text-decoration: none;
						text-align: center;
						font-weight: bold;
					}

					.home {
						background: #32cd72;
						color: #0d0e10;
					}

					.logout {
						background: #292d33;
						color: white;
					}

					@media(max-width: 600px) {
						.navbar {
							padding: 18px;
						}

						.container {
							margin: 20px auto;
						}

						.profile-header {
							padding: 20px;
						}

						.menu-links {
							grid-template-columns: 1fr;
						}

						.buttons {
							flex-direction: column;
						}
					}
				</style>
			</head>

			<body>

				<!-- Navbar -->
				<div class="navbar">
					<div class="logo">TastyTap</div>

					<div>
						<a href="rest">Home</a>
						<a href="cart.jsp">Cart 🛒</a>
					</div>
				</div>

				<div class="container">

					<h1 class="page-title">My Account</h1>

					<!-- Profile Header -->
					<div class="profile-header">

						<div class="avatar">
							<%= initial %>
						</div>

						<div>
							<h2>
								<%= userName %>
							</h2>
							<p>Welcome back to TastyTap!</p>
						</div>

					</div>

					<!-- Personal Information -->
					<div class="section">

						<h3>Personal Information</h3>

						<div class="info-row">
							<label>FULL NAME</label>
							<p>
								<%= userName %>
							</p>
						</div>

						<div class="info-row">
							<label>EMAIL ADDRESS</label>
							<p>
								<%= email %>
							</p>
						</div>

					</div>

					<!-- Delivery Address -->
					<div class="section">

						<h3>📍 Delivery Address</h3>

						<div class="info-row">
							<label>DEFAULT ADDRESS</label>
							<p>
								<%= address %>
							</p>
						</div>

					</div>

					<!-- Customer Activities -->
					<div class="section">

						<h3>My Activities</h3>

						<div class="menu-links">

							<a href="myOrders" class="menu-card">
								<span>📦</span>
								<strong>My Orders</strong>
								<p>View your previous and current orders</p>
							</a>

							<a href="cart.jsp" class="menu-card">
								<span>🛒</span>
								<strong>My Cart</strong>
								<p>View your selected food items</p>
							</a>

						</div>

					</div>

					<!-- Bottom Buttons -->
					<div class="buttons">

						<a href="rest" class="btn home">
							Continue Shopping
						</a>

						<a href="logout" class="btn logout">
							Logout
						</a>

					</div>

				</div>

			</body>

			</html>
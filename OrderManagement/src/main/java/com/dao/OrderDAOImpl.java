package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.model.Order;
import com.utility.DBUtility;

public class OrderDAOImpl implements OrderDAO {
	
	public int insertOrder(Order order) {
		int noOfRows=0;
		String sql="INSERT INTO ORDERS VALUES (?,?,?,?)";
		try(Connection con=DBUtility.getInstance().getDBConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1,order.getOrder_id());
			ps.setString(2, order.getCustomer_name());
			ps.setString(3, order.getProduct_name());
			ps.setInt(4,order.getQuantity());
			noOfRows=ps.executeUpdate();
		}catch(Exception e) {
			System.err.println("INSERT ORDER"+e.getMessage());
		}
		return noOfRows;
	}
	
	public List<Order> getAllOrders(){
		List<Order> orderList=new ArrayList<Order>();
		String sql="SELECT * FROM ORDERS";
		try(Connection con=DBUtility.getInstance().getDBConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Order order=new Order(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getInt(4));
				orderList.add(order);
			}
			}catch(Exception e) {
				System.err.println("READ ALL ORDERS"+e.getMessage());
			}
			return orderList;
		}
	
	public int deleteOrder(int oid) {
		int noOfRows=0;
		String sql="DELETE FROM ORDERS WHERE order_id=?";
		try(Connection con=DBUtility.getInstance().getDBConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setInt(1,oid);
			
			noOfRows=ps.executeUpdate();
		}catch(Exception e) {
			System.err.println("DELETE ORDER"+e.getMessage());
		}
		return noOfRows;
	}
	
	public int updateOrder(Order order) {
		int noOfRows=0;
		String sql="UPDATE ORDERS SET customer_name=?, product_name=?, quantity=? WHERE order_id=?";
		try(Connection con=DBUtility.getInstance().getDBConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			
			ps.setString(1, order.getCustomer_name());
			ps.setString(2, order.getProduct_name());
			ps.setInt(3,order.getQuantity());
			ps.setInt(4,order.getOrder_id());
			
			noOfRows=ps.executeUpdate();
		}catch(Exception e) {
			System.err.println("UPDATE ORDER"+e.getMessage());
		}
		return noOfRows;
	}
	
	public Order findOrderById(int id) {
		Order order = null;
		String sql = "SELECT * FROM ORDERS WHERE order_id=?";

		try (Connection con = DBUtility.getInstance().getDBConnection();
				PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				order = new Order(rs.getInt(1), rs.getString(2), rs.getString(3),rs.getInt(4));
			}
		} catch (Exception e) {
			System.err.println("READ ORDER BY ID " + e.getMessage());
		}
		return order;
	}

}

package com.dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;

import com.entity.Posts;
import com.entity.User;
import com.util.Connection;
import com.util.InputStream;

public class PostDao {
	
	public static EntityManager entityManager = Connection.getEntityManager();
	public static Scanner sc = new Scanner(System.in);
	public static Posts createPost() {
		Posts post = new Posts();
		post.setTitle(InputStream.getString("Enter the Title"));
		post.setContent(InputStream.getString("Enter Your Content"));
		Integer id = InputStream.getInteger("Enter User Id");
		User user = entityManager.find(User.class, id);
		if(user == null) {
			System.out.println("\n========================================================\n");
			user = new User();
			user.setEmail(InputStream.getString("Enter Email"));
			user.setUsername(InputStream.getString("Enter Username"));
			user.setPassword(InputStream.getString("Enter Password"));
			entityManager.getTransaction().begin();
			entityManager.persist(user);
			entityManager.getTransaction().commit();
			
			post.setAuthor_id(user);
			post.setCreated_at(LocalDate.now());
			post.setUpdated_at(LocalDate.now());
			
			entityManager.getTransaction().begin();
			entityManager.persist(post);
			entityManager.getTransaction().commit();
			
			return post;
			
		}
		else {
			post.setAuthor_id(user);
			post.setCreated_at(LocalDate.now());
			post.setUpdated_at(LocalDate.now());
			
			entityManager.getTransaction().begin();
			entityManager.persist(post);
			entityManager.getTransaction().commit();
			sc.nextLine();
			return post;
		}
	}
	
	public static Posts readSingleposts(Integer id) {
		return entityManager.find(Posts.class, id);
	}
	
	public static List<Posts> readPost(Integer id){
		User user = entityManager.find(User.class, id);
		List<Posts> arr = entityManager.createQuery("select p from Posts p where p.author_id = :ides").setParameter("ides", user).getResultList();
		return arr;
	}
	
	public static void deletePost(Integer id) {
		Posts post = entityManager.find(Posts.class, id);
		
		if(post != null) {
			entityManager.getTransaction().begin();
			entityManager.remove(post);
			entityManager.getTransaction().commit();
			
			System.out.println("Deletion is successfull");
		}
		else {
			System.out.println("Enter Valid post id");
		}
	}
	
	
	public static User createUser() {
		User user = new User();
		user.setEmail(InputStream.getString("Enter Email"));
		user.setUsername(InputStream.getString("Enter Username"));
		user.setPassword(InputStream.getString("Enter Password"));
		entityManager.getTransaction().begin();
		entityManager.persist(user);
		entityManager.getTransaction().commit();
		
		return user;
	}
	

}

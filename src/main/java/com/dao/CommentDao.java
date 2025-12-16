package com.dao;


import java.time.LocalDate;
import java.util.List;

import javax.persistence.EntityManager;

import com.entity.Comments;
import com.entity.Posts;
import com.entity.User;
import com.util.Connection;
import com.util.InputStream;

public class CommentDao {
	public static EntityManager entityManager = Connection.getEntityManager();
	
	public static void createComment() {
		Comments comment = new Comments();
		Integer id = InputStream.getInteger("Enter post id to Comment");
		Posts post = entityManager.find(Posts.class, id);
		if(post != null) {
			comment.setPost_id(post);
			comment.setContent(InputStream.getString("Enter the Comment"));
			Integer aid = InputStream.getInteger("Enter User id");
			User user = entityManager.find(User.class, aid);
			if(user != null) {
				comment.setAuthor_id(user);
				comment.setCreated_at(LocalDate.now());
				System.out.println("Comment Added Successfully");
			}
			else {
				System.out.println("Enter Valid User Id.");
			}
			
		}
		else {
			System.out.println("Enter valid post");
		}
	}
	
	public static List<Comments> readByUserId(Integer user){
		User use = entityManager.find(User.class, user);
		List<Comments> list = entityManager.createQuery("select c from Comment c where c.author_id = :id").setParameter("id", use).getResultList();
		return list;
	}
	
	public static List<Comments> readByPostId(Integer comm){
		Comments com = entityManager.find(Comments.class, comm);
		List<Comments> list = entityManager.createQuery("select c from Comment c where c.post_id = :id").setParameter("id", com).getResultList();
		return list;
	}
	
	public static Comments readSingleComment(Integer id) {
		return entityManager.find(Comments.class, id);
		
	}
	
	public static void deleteComment(Integer id) {
		Comments comm = entityManager.find(Comments.class, id);
		if(comm !=  null) {
			entityManager.getTransaction().begin();
			entityManager.remove(comm);
			entityManager.getTransaction().commit();
		}
		else System.out.println("Enter Valid Comment id to delete....");
	}

}

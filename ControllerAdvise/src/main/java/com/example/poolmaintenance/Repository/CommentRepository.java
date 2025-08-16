package com.example.poolmaintenance.Repository;

import com.example.poolmaintenance.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Integer> {

    Comment findCommentById(Integer id);

    @Query("select c from Comment c where c.companyId=?1")
    List<Comment> giveByListByCompanyId(Integer companyId);

    @Query("select c from Comment  c where c.userId=?1 and c.companyId=?2")
    Comment giveByUserIdAndCompanyId(Integer userId,Integer companyId);

    @Query("select c from Comment c where c.companyId=?1 and c.rating>=?2")
    List<Comment> giveByCompanyIdAndMinRating(Integer companyId, Integer rating);
}

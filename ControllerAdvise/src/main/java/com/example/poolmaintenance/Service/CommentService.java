package com.example.poolmaintenance.Service;

import com.example.poolmaintenance.Api.ApiException;
import com.example.poolmaintenance.Model.Comment;
import com.example.poolmaintenance.Model.Company;
import com.example.poolmaintenance.Model.ServiceBooking;
import com.example.poolmaintenance.Model.User;
import com.example.poolmaintenance.Repository.CommentRepository;
import com.example.poolmaintenance.Repository.CompanyRepository;
import com.example.poolmaintenance.Repository.ServiceBookingRepository;
import com.example.poolmaintenance.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final ServiceBookingRepository serviceBookingRepository;

    public List<Comment> getComment(){
        return commentRepository.findAll();
    }

    public void addComment(Comment comment){
        Company company = companyRepository.findCompaniesById(comment.getCompanyId());
        if (company == null) {
            throw new ApiException("The company not found");
        }
        User user = userRepository.findUserById(comment.getUserId());
        if (user == null){
            throw new ApiException("User not found");
        }

        ServiceBooking serviceBooking = serviceBookingRepository.findServiceBookingByUserIdAndCompanyIdAndStatus(comment.getUserId(),comment.getCompanyId(),"completed");

        if (serviceBooking == null){
            throw new ApiException("User has no completed service with this company");
        }
        commentRepository.save(comment);

    }

    public List<Comment> getCommentByCompanyId(Integer companyId){
        List<Comment> comments = commentRepository.giveByListByCompanyId(companyId);
        if (comments.isEmpty()){
            throw new ApiException("companyId not found");
        }
        return comments;
    }

    public List<Comment> getByCompanyIdAndMinRating(Integer companyId, Integer rating){
        List<Comment> comments = commentRepository.giveByCompanyIdAndMinRating(companyId, rating);
        if (comments.isEmpty()){
            throw new ApiException("no comments match this rating for companyId");
        }
        return comments;
    }
}

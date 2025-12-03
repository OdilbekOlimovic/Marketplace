package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.CommentLikedto;
import Odiljon_Olimovich.model.Comment;
import Odiljon_Olimovich.model.CommentLike;
import Odiljon_Olimovich.model.Profile;
import Odiljon_Olimovich.model.Result;
import Odiljon_Olimovich.repository.CommentLikeRepo;
import Odiljon_Olimovich.repository.CommentRepo;
import Odiljon_Olimovich.repository.ProfileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentLikeService {

    @Autowired
    CommentLikeRepo commentLikeRepo;

    @Autowired
    ProfileRepo profileRepo;

    @Autowired
    CommentRepo commentRepo;


    // get all
    public List<CommentLike> getCommentLikes() {
        return commentLikeRepo.findAll();
    }


    // get by id
    public CommentLike getCommentLike(Long id) {
        return commentLikeRepo.findById(id).get();
    }


    // create
    public Result addCommentLike(CommentLikedto commentLikedto) {
        boolean exists = commentLikeRepo.existsByText(commentLikedto.getText());
        if (exists) {
            return new Result(false, "Comment already exists");
        }
        CommentLike commentLike = new CommentLike();
        commentLike.setText(commentLikedto.getText());

        Optional<Profile> profileOptional = profileRepo.findById(commentLikedto.getComments());
        Profile profile = profileOptional.get();
        commentLike.setProfiles((List<Profile>) profile);

        Optional<Comment> commentOptional = commentRepo.findById(commentLikedto.getComments());
        Comment comment = commentOptional.get();
        commentLike.setComments((List<Comment>) comment);
        commentLikeRepo.save(commentLike);
        return new Result(true, "Comment added");
    }


    // update
    public Result updateCommentLike(CommentLikedto commentLikedto, Long id) {
        Optional<CommentLike> commentLikeOptional = commentLikeRepo.findById(id);
        if (commentLikeOptional.isPresent()) {
            CommentLike commentLike = commentLikeOptional.get();
            commentLike.setText(commentLikedto.getText());

            Optional<Profile> profileOptional = profileRepo.findById(commentLikedto.getProfiles());
            Profile profile = profileOptional.get();
            commentLike.setProfiles((List<Profile>) profile);

            Optional<Comment> commentOptional = commentRepo.findById(commentLikedto.getComments());
            Comment comment = commentOptional.get();
            commentLike.setComments((List<Comment>) comment);

            commentLikeRepo.save(commentLike);
            return new Result(true, "Comment updated");
        }
        return new Result(false, "Comment not found");
    }

    // delete
    public Result deleteCommentLike(Long id) {
        commentLikeRepo.deleteById(id);
        return new Result(true, "Comment deleted");
    }
}

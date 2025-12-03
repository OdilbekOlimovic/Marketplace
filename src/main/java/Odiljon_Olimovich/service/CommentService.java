package Odiljon_Olimovich.service;


import Odiljon_Olimovich.dto.Commentdto;
import Odiljon_Olimovich.model.*;
import Odiljon_Olimovich.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {


    @Autowired
    CommentRepo commentRepo;

    @Autowired
    ProfileRepo profileRepo;

    @Autowired
    PhotoRepo photoRepo;

    @Autowired
    LikeRepo likeRepo;

    @Autowired
    DislikeRepo dislikeRepo;


    // get all
    public List<Comment> findall(){
        return commentRepo.findAll();
    }

    // get by id
    public Comment findById(Long id){
        return commentRepo.findById(id).get();
    }

    // create
    public Result save(Commentdto commentdto){
        boolean exists = commentRepo.existsByText(commentdto.getText());
        if(exists){
            return new Result(false, "This comment already exists");
        }
        Comment comment = new Comment();
        comment.setText(commentdto.getText());

        Optional<Profile> profileOptional = profileRepo.findById(commentdto.getProfiles());
        Profile profile = profileOptional.get();
        comment.setProfiles((List<Profile>) profile);

        Optional<Photo> photoOptional = photoRepo.findById(commentdto.getPhotos());
        Photo photo = photoOptional.get();
        comment.setPhotos((List<Photo>) photo);

        Optional<Like> likeOptional = likeRepo.findById(commentdto.getLikes());
        Like like = likeOptional.get();
        comment.setLikes((List<Like>) like);

        Optional<Dislike> dislikeOptional = dislikeRepo.findById(commentdto.getDislikes());
        Dislike dislike = dislikeOptional.get();
        comment.setDislikes((List<Dislike>) dislike);
        commentRepo.save(comment);
        return new Result(true, "Comment saved");
    }

    // update
    public Result update(Commentdto commentdto, Long id){
        Optional<Comment> comment = commentRepo.findById(id);
        if(comment.isPresent()){
            Comment comm = comment.get();
            comm.setText(commentdto.getText());

            Optional<Profile> profileOptional = profileRepo.findById(commentdto.getProfiles());
            Profile profile = profileOptional.get();
            comm.setProfiles((List<Profile>) profile);

            Optional<Photo> photoOptional = photoRepo.findById(commentdto.getPhotos());
            Photo photo = photoOptional.get();
            comm.setPhotos((List<Photo>) photo);

            Optional<Like> likeOptional = likeRepo.findById(commentdto.getLikes());
            Like like = likeOptional.get();
            comm.setLikes((List<Like>) like);

            Optional<Dislike> dislikeOptional = dislikeRepo.findById(commentdto.getDislikes());
            Dislike dislike = dislikeOptional.get();
            comm.setDislikes((List<Dislike>) dislike);
            commentRepo.save(comm);
            return new Result(true, "Comment updated");
        }
        return new Result(false, "Comment not found");
    }

    // delete
    public Result delete(Long id){
        commentRepo.deleteById(id);
        return new Result(true, "Comment deleted");
    }
}

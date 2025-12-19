package com.korit.post_mini_project_back.service;

import com.korit.post_mini_project_back.dto.request.CreatePostDto;
import com.korit.post_mini_project_back.entity.ImageFile;
import com.korit.post_mini_project_back.entity.Post;
import com.korit.post_mini_project_back.mapper.ImageFileMapper;
import com.korit.post_mini_project_back.mapper.PostMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PostService {

    private final FileService fileService;
    private final PostMapper postMapper;
    private final ImageFileMapper imageFileMapper;

    @Transactional(rollbackFor = Exception.class)
    public void createPost(CreatePostDto dto) {
        List<ImageFile> files = fileService.upload("post", dto.getFiles());
        Post post = dto.toEntity();
        postMapper.insert(post);
        if (files == null) {
            return;
        }
        files.forEach(file -> file.setReferenceId(post.getPostId()));
        imageFileMapper.insertToMany(files);
    }
}

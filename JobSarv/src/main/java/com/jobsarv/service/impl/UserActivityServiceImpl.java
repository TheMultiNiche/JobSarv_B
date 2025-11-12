package com.jobsarv.service.impl;

import com.jobsarv.dto.UserActivityDTO;
import com.jobsarv.entity.User;
import com.jobsarv.entity.UserActivity;
import com.jobsarv.exception.ResourceNotFoundException;
import com.jobsarv.repository.UserActivityRepository;
import com.jobsarv.repository.UserRepository;
import com.jobsarv.service.UserActivityService;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserActivityServiceImpl implements UserActivityService {

    private final UserActivityRepository userActivityRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public UserActivityServiceImpl(UserActivityRepository userActivityRepository, UserRepository userRepository, ModelMapper modelMapper) {
        this.userActivityRepository = userActivityRepository;
        this.userRepository = userRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional
    public UserActivityDTO createActivity(UserActivityDTO activityDTO) {
        User user = userRepository.findById(activityDTO.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", activityDTO.getUserId()));
        


        UserActivity activity = new UserActivity();
        activity.setUser(user);
        activity.setStatus(activityDTO.getStatus());
        activity.setInputType(activityDTO.getInputType());
        activity.setOutputType(activityDTO.getOutputType());
        activity.setMetadata(activityDTO.getMetadata());

        UserActivity savedActivity = userActivityRepository.save(activity);
        return convertToDTO(savedActivity);
    }

    @Override
    @Transactional(readOnly = true)
    public UserActivityDTO getActivityById(Long id) {
        UserActivity activity = userActivityRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Activity not found with id: " + id));
        return convertToDTO(activity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserActivityDTO> getActivitiesByUserId(Long userId, Pageable pageable) {
        return userActivityRepository.findByUserId(userId, pageable)
                .map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserActivityDTO> getActivitiesByToolId(Long toolId, Pageable pageable) {
        return userActivityRepository.findByToolId(toolId, pageable)
                .map(this::convertToDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserActivityDTO> getAllActivities(Pageable pageable) {
        return userActivityRepository.findAll(pageable)
                .map(this::convertToDTO);
    }

    private UserActivityDTO convertToDTO(UserActivity activity) {
        UserActivityDTO dto = modelMapper.map(activity, UserActivityDTO.class);
        dto.setUserId(activity.getUser().getId());
        dto.setUserName(activity.getUser().getEmail()); // Assuming email is used as username
        return dto;
    }
}

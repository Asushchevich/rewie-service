package com.itm.space.reviewservice.repository;

import com.itm.space.reviewservice.BaseIntegrationTest;
import com.itm.space.reviewservice.domain.MentorEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.assertj.core.api.Assertions.assertThat;

class MentorEntityRepositoryIntegrationTests extends BaseIntegrationTest {

    @Autowired
    private MentorEntityRepository mentorEntityRepository;

    @Test
    @DisplayName("Тест на сохранение ментора и проверку автоматической установки времени сохранения")
    public void givenCreatedMentor_whenGetById_thenCreatedAtIsNotNull() {

        MentorEntity mentor = MentorEntity.builder()
                .isArchived(false)
                .firstName("test_first_name")
                .middleName("test_middle_name")
                .lastName("test_last_name")
                .build();
        mentorEntityRepository.save(mentor);

        MentorEntity receivedMentor = mentorEntityRepository.findById(mentor.getId()).orElse(null);

        assertThat(receivedMentor.getCreatedAt()).isNotNull();
    }

    @Test
    @DisplayName("Тест на обновление ментора и проверку автоматической установки времени обновления")
    public void givenUpdatedMentor_whenGetById_thenUpdatedAtChanged() {

        MentorEntity mentor = MentorEntity.builder()
                .isArchived(false)
                .firstName("test_first_name")
                .middleName("test_middle_name")
                .lastName("test_last_name")
                .build();
        mentorEntityRepository.save(mentor);
        MentorEntity mentorToUpdate = mentorEntityRepository.findById(mentor.getId()).orElse(null);
        mentorToUpdate.setFirstName("changed_name");
        mentorEntityRepository.save(mentorToUpdate);

        MentorEntity updatedMentor = mentorEntityRepository.findById(mentorToUpdate.getId()).orElse(null);

        assertThat(updatedMentor).isNotNull();
        assertThat(updatedMentor.getUpdatedAt()).isNotEqualTo(mentorToUpdate.getUpdatedAt());
    }
}
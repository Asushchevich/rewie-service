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
                .is_archived(false)
                .first_name("test_first_name")
                .middle_name("test_middle_name")
                .last_name("test_last_name")
                .build();
        mentorEntityRepository.save(mentor);

        MentorEntity receivedMentor = mentorEntityRepository.findById(mentor.getId()).orElse(null);

        assertThat(receivedMentor.getCreated_at()).isNotNull();
    }

    @Test
    @DisplayName("Тест на обновление ментора и проверку автоматической установки времени обновления")
    public void givenUpdatedMentor_whenGetById_thenUpdatedAtChanged() {

        MentorEntity mentor = MentorEntity.builder()
                .is_archived(false)
                .first_name("test_first_name")
                .middle_name("test_middle_name")
                .last_name("test_last_name")
                .build();
        mentorEntityRepository.save(mentor);
        MentorEntity mentorToUpdate = mentorEntityRepository.findById(mentor.getId()).orElse(null);
        mentorToUpdate.setFirst_name("changed_name");
        mentorEntityRepository.save(mentorToUpdate);

        MentorEntity updatedMentor = mentorEntityRepository.findById(mentorToUpdate.getId()).orElse(null);

        assertThat(updatedMentor).isNotNull();
        assertThat(updatedMentor.getUpdated_at()).isNotEqualTo(mentorToUpdate.getUpdated_at());
    }
}
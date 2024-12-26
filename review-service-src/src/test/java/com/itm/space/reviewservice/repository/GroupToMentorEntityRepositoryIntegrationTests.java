package com.itm.space.reviewservice.repository;

import com.github.database.rider.core.api.dataset.DataSet;
import com.github.database.rider.core.api.dataset.ExpectedDataSet;
import com.itm.space.reviewservice.BaseIntegrationTest;
import com.itm.space.reviewservice.domain.GroupToMentorEntity;
import com.itm.space.reviewservice.domain.MentorEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

class GroupToMentorEntityRepositoryIntegrationTests extends BaseIntegrationTest {

    @Autowired
    private GroupToMentorEntityRepository groupToMentorEntityRepository;

    @Autowired
    private MentorEntityRepository mentorEntityRepository;

    @Test
    @Transactional
    @DisplayName("Тест на сохранение и получение созданной сущности GroupToMentor")
    @DataSet(value = "dataset/groupToMentor/01-groupToMentor.yml", cleanBefore = true, cleanAfter = true)
    @ExpectedDataSet(value = "dataset/groupToMentor/02-groupToMentor.yml", ignoreCols = {"id"})
    public void givenCreatedEntity_whenGetById_thenReceivingCreatedGroupToMentor() {

        MentorEntity mentorEntity = mentorEntityRepository.findById(UUID.fromString("550e8400-e29b-41d4-a716-446655440000")).orElse(null);

        GroupToMentorEntity groupToMentorEntity = GroupToMentorEntity.builder()
                .group_name(UUID.fromString("de3d9106-3f7b-4a8b-9607-ca9aa39b333a"))
                .mentor_id(mentorEntity)
                .build();

        groupToMentorEntityRepository.save(groupToMentorEntity);

        GroupToMentorEntity receivedGroupToMentorEntity = groupToMentorEntityRepository.
                findById(groupToMentorEntity.getId()).orElse(null);

        assertThat(groupToMentorEntityRepository.count()).isEqualTo(1);
        assertThat(receivedGroupToMentorEntity).isEqualTo(groupToMentorEntity);
    }

    @Test
    @DisplayName("Тест на обновление сущности GroupToMentor")
    @DataSet(value = "dataset/groupToMentor/02-groupToMentor.yml", cleanBefore = true, cleanAfter = true)
    @ExpectedDataSet(value = "dataset/groupToMentor/03-groupToMentor.yml")
    public void givenUpdatedEntity_whenGetById_thenGetUpdatedReview() {

        GroupToMentorEntity groupToMentorEntity = groupToMentorEntityRepository.findById(UUID.fromString("adf50f3f-751b-4e2b-876d-2fd3dbc64b0d")).orElse(null);
        groupToMentorEntity.setGroup_name(UUID.fromString("55054007-9b6f-45c3-9f37-6b1bb2517764"));

        GroupToMentorEntity updatedGroupToMentorEntity = groupToMentorEntityRepository.save(groupToMentorEntity);

        GroupToMentorEntity receivedGroupToMentorEntity = groupToMentorEntityRepository.
                findById(updatedGroupToMentorEntity.getId()).orElse(null);

        assertThat(receivedGroupToMentorEntity).isNotNull();
        assertThat(receivedGroupToMentorEntity.getGroup_name()).isEqualTo(updatedGroupToMentorEntity.getGroup_name());
    }
}

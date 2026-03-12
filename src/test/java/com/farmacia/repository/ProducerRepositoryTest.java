package com.farmacia.repository;

import com.farmacia.domain.Producer;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@ExtendWith(MockitoExtension.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ProducerRepositoryTest {

    @InjectMocks
    private ProducerRepository repository;

    @Mock
    private ProducerData producerData;

    private final List<Producer> producerList = new ArrayList<>();

    @BeforeEach
    void init() {
        var ritalina = Producer.builder().id(1L).nome("ritalina").dataCadastro(LocalDateTime.now()).quantEstoque(Integer.bitCount(50)).preco(BigDecimal.valueOf(50.00)).build();
        var rivotril = Producer.builder().id(2L).nome("rivotril").dataCadastro(LocalDateTime.now()).quantEstoque(Integer.bitCount(20)).preco(BigDecimal.valueOf(10.00)).build();

        producerList.addAll(List.of(ritalina, rivotril));
    }

    @Test
    @DisplayName("return all producers")
    @Order(1)
    void findAllReturnAllProducers() {
        BDDMockito.when(producerData.getProducers()).thenReturn(producerList);
        var producers = repository.findAll();

        Assertions.assertThat(producers).isNotNull().hasSameElementsAs(producerList);
    }

    @Test
    @DisplayName("return a producer find by id")
    @Order(2)
    void findByIdReturnProducer() {
        BDDMockito.when(producerData.getProducers()).thenReturn(producerList);
        var expectedProducer = producerList.getFirst();

        var producer = repository.findById(expectedProducer.getId());

        Assertions.assertThat(producer).isPresent().contains(expectedProducer);
    }

    @Test
    @DisplayName("findByName returns empty list when name is null")
    @Order(3)
    void findByNameReturnProducer() {
        BDDMockito.when(producerData.getProducers()).thenReturn(producerList);
        var producer = repository.findByName(null);

        Assertions.assertThat(producer).isNotNull().isEmpty();
    }

    @Test
    @DisplayName("findByName returns list with found object when name exists")
    @Order(4)
    void findByName_ReturnsFoundProducerList_WhenNameIsFound() {
        BDDMockito.when(producerData.getProducers()).thenReturn(producerList);

        var expectedProducer = producerList.getFirst();
        var producers = repository.findByName(expectedProducer.getNome());
        Assertions.assertThat(producers).hasSize(1).contains(expectedProducer);
    }

    @Test
    @DisplayName("save a create producer")
    @Order(5)
    void save_CreatesProducer() {
        BDDMockito.when(producerData.getProducers()).thenReturn(producerList);

        var producerToSave = Producer.builder().id(99L).preco(BigDecimal.valueOf(10.00)).quantEstoque(20).nome("Ritalina Generica").build();
        var producer = repository.save(producerToSave);

        Assertions.assertThat(producer).isEqualTo(producerToSave).hasNoNullFieldsOrProperties();
        var producerSaveOptional = repository.findById(producerToSave.getId());

        Assertions.assertThat(producerSaveOptional).isPresent().contains(producerToSave);
    }

    @Test
    @DisplayName("delete removes a producer")
    @Order(6)
    void delete_RemovesProducer() {
        BDDMockito.when(producerData.getProducers()).thenReturn(producerList);

        var producerToDelete = producerList.getFirst();
        repository.delete(producerToDelete);

        var producers = repository.findAll();

        Assertions.assertThat(producers).isNotEmpty().doesNotContain(producerToDelete);


    }


    @Test
    @DisplayName("update updates a producer")
    @Order(7)
    void update_UpdatesProducer() {
        BDDMockito.when(producerData.getProducers()).thenReturn(producerList);
        var producerToUpdate = this.producerList.getFirst();
        producerToUpdate.setNome("Remedio caseiro");

        repository.update(producerToUpdate);

        var producerUpdateOptional = repository.findById(producerToUpdate.getId());

        Assertions.assertThat(producerUpdateOptional).isPresent();
        Assertions.assertThat(producerUpdateOptional.get().getNome()).isEqualTo(producerToUpdate.getNome());
    }


}
package com.felipesouza.at2_t1;

import com.felipesouza.at2_t1.model.Disciplina;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class DisciplinaControllerTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void deveListarDisciplinas() {
        ResponseEntity<Disciplina[]> response = restTemplate.getForEntity("/disciplinas", Disciplina[].class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody()).isNotEmpty();
    }

    @Test
    void deveCriarDisciplina() {
        Disciplina nova = new Disciplina(null, "POO", "Prof. Felipe");
        ResponseEntity<Disciplina> response = restTemplate.postForEntity("/disciplinas", nova, Disciplina.class);
        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(response.getBody().getId()).isNotNull();
    }
}
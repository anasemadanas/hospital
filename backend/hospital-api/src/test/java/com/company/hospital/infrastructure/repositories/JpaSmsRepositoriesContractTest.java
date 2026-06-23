package com.company.hospital.infrastructure.repositories;
import org.junit.jupiter.api.Test; import org.springframework.data.domain.Pageable; import org.springframework.data.jpa.repository.Query; import java.time.Instant; import static org.assertj.core.api.Assertions.assertThat;
class JpaSmsRepositoriesContractTest { @Test void dueQueueQueryIsDeclared() throws Exception {var method=JpaSmsRepositories.Messages.class.getDeclaredMethod("due",Instant.class,Pageable.class);assertThat(method.isAnnotationPresent(Query.class)).isTrue();} }

package io.spoud.agoora.agents.api.quarkus;

import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.module.paramnames.ParameterNamesModule;
import io.quarkus.arc.DefaultBean;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Singleton;

/**
 * Produces a Jackson 2 {@link ObjectMapper} bean for the agents.
 *
 * <p>Quarkus 4 moved quarkus-jackson to Jackson 3 ({@code tools.jackson}) and stopped producing a
 * {@code com.fasterxml.jackson.databind.ObjectMapper} bean, which the agents still inject. This
 * producer restores it with the defaults Quarkus 3 applied, so serialized output stays the same.
 */
@Singleton
public class Jackson2ObjectMapperProducer {

  @Produces
  @Singleton
  @DefaultBean
  public ObjectMapper objectMapper() {
    return new ObjectMapper()
        .registerModule(new Jdk8Module())
        .registerModule(new JavaTimeModule())
        .registerModule(new ParameterNamesModule())
        .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
        .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
  }
}

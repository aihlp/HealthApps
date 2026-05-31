package com.medmonitoring.core.normalization;

import com.medmonitoring.core.domain.repository.EventRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class NormalizerService_Factory implements Factory<NormalizerService> {
  private final Provider<EventRepository> repositoryProvider;

  private NormalizerService_Factory(Provider<EventRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public NormalizerService get() {
    return newInstance(repositoryProvider.get());
  }

  public static NormalizerService_Factory create(Provider<EventRepository> repositoryProvider) {
    return new NormalizerService_Factory(repositoryProvider);
  }

  public static NormalizerService newInstance(EventRepository repository) {
    return new NormalizerService(repository);
  }
}

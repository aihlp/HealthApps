package com.medmonitoring.core.ingestion;

import com.medmonitoring.core.domain.repository.EventRepository;
import com.medmonitoring.core.normalization.NormalizerService;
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
public final class IngestionManager_Factory implements Factory<IngestionManager> {
  private final Provider<EventRepository> repositoryProvider;

  private final Provider<NormalizerService> normalizerServiceProvider;

  private IngestionManager_Factory(Provider<EventRepository> repositoryProvider,
      Provider<NormalizerService> normalizerServiceProvider) {
    this.repositoryProvider = repositoryProvider;
    this.normalizerServiceProvider = normalizerServiceProvider;
  }

  @Override
  public IngestionManager get() {
    return newInstance(repositoryProvider.get(), normalizerServiceProvider.get());
  }

  public static IngestionManager_Factory create(Provider<EventRepository> repositoryProvider,
      Provider<NormalizerService> normalizerServiceProvider) {
    return new IngestionManager_Factory(repositoryProvider, normalizerServiceProvider);
  }

  public static IngestionManager newInstance(EventRepository repository,
      NormalizerService normalizerService) {
    return new IngestionManager(repository, normalizerService);
  }
}

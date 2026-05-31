package com.medmonitoring.app.ui;

import com.medmonitoring.core.analytics.AnalyticsEngine;
import com.medmonitoring.core.domain.repository.EventRepository;
import com.medmonitoring.core.ingestion.IngestionManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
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
public final class MedViewModel_Factory implements Factory<MedViewModel> {
  private final Provider<EventRepository> repositoryProvider;

  private final Provider<IngestionManager> ingestionManagerProvider;

  private final Provider<AnalyticsEngine> analyticsEngineProvider;

  private MedViewModel_Factory(Provider<EventRepository> repositoryProvider,
      Provider<IngestionManager> ingestionManagerProvider,
      Provider<AnalyticsEngine> analyticsEngineProvider) {
    this.repositoryProvider = repositoryProvider;
    this.ingestionManagerProvider = ingestionManagerProvider;
    this.analyticsEngineProvider = analyticsEngineProvider;
  }

  @Override
  public MedViewModel get() {
    return newInstance(repositoryProvider.get(), ingestionManagerProvider.get(), analyticsEngineProvider.get());
  }

  public static MedViewModel_Factory create(Provider<EventRepository> repositoryProvider,
      Provider<IngestionManager> ingestionManagerProvider,
      Provider<AnalyticsEngine> analyticsEngineProvider) {
    return new MedViewModel_Factory(repositoryProvider, ingestionManagerProvider, analyticsEngineProvider);
  }

  public static MedViewModel newInstance(EventRepository repository,
      IngestionManager ingestionManager, AnalyticsEngine analyticsEngine) {
    return new MedViewModel(repository, ingestionManager, analyticsEngine);
  }
}

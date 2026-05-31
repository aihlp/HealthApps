package com.medmonitoring.app.di;

import com.medmonitoring.core.domain.repository.EventRepository;
import com.medmonitoring.core.storage.repository.EventRepositoryImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideEventRepositoryFactory implements Factory<EventRepository> {
  private final Provider<EventRepositoryImpl> implProvider;

  private DatabaseModule_ProvideEventRepositoryFactory(Provider<EventRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public EventRepository get() {
    return provideEventRepository(implProvider.get());
  }

  public static DatabaseModule_ProvideEventRepositoryFactory create(
      Provider<EventRepositoryImpl> implProvider) {
    return new DatabaseModule_ProvideEventRepositoryFactory(implProvider);
  }

  public static EventRepository provideEventRepository(EventRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideEventRepository(impl));
  }
}

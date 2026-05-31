package com.medmonitoring.core.storage.repository;

import com.medmonitoring.core.storage.db.MedDatabase;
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
public final class EventRepositoryImpl_Factory implements Factory<EventRepositoryImpl> {
  private final Provider<MedDatabase> dbProvider;

  private EventRepositoryImpl_Factory(Provider<MedDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public EventRepositoryImpl get() {
    return newInstance(dbProvider.get());
  }

  public static EventRepositoryImpl_Factory create(Provider<MedDatabase> dbProvider) {
    return new EventRepositoryImpl_Factory(dbProvider);
  }

  public static EventRepositoryImpl newInstance(MedDatabase db) {
    return new EventRepositoryImpl(db);
  }
}

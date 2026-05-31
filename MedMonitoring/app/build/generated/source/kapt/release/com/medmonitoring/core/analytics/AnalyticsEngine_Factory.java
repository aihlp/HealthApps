package com.medmonitoring.core.analytics;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class AnalyticsEngine_Factory implements Factory<AnalyticsEngine> {
  @Override
  public AnalyticsEngine get() {
    return newInstance();
  }

  public static AnalyticsEngine_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AnalyticsEngine newInstance() {
    return new AnalyticsEngine();
  }

  private static final class InstanceHolder {
    static final AnalyticsEngine_Factory INSTANCE = new AnalyticsEngine_Factory();
  }
}

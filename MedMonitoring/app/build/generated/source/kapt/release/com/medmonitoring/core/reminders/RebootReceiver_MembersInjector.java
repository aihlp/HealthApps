package com.medmonitoring.core.reminders;

import com.medmonitoring.core.storage.db.MedDatabase;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.Provider;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;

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
public final class RebootReceiver_MembersInjector implements MembersInjector<RebootReceiver> {
  private final Provider<MedDatabase> dbProvider;

  private RebootReceiver_MembersInjector(Provider<MedDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public void injectMembers(RebootReceiver instance) {
    injectDb(instance, dbProvider.get());
  }

  public static MembersInjector<RebootReceiver> create(Provider<MedDatabase> dbProvider) {
    return new RebootReceiver_MembersInjector(dbProvider);
  }

  @InjectedFieldSignature("com.medmonitoring.core.reminders.RebootReceiver.db")
  public static void injectDb(RebootReceiver instance, MedDatabase db) {
    instance.db = db;
  }
}

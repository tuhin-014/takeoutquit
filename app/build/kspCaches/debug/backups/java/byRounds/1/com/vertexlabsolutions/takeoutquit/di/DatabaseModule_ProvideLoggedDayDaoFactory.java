package com.vertexlabsolutions.takeoutquit.di;

import com.vertexlabsolutions.takeoutquit.data.local.AppDatabase;
import com.vertexlabsolutions.takeoutquit.data.local.LoggedDayDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class DatabaseModule_ProvideLoggedDayDaoFactory implements Factory<LoggedDayDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideLoggedDayDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public LoggedDayDao get() {
    return provideLoggedDayDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideLoggedDayDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideLoggedDayDaoFactory(databaseProvider);
  }

  public static LoggedDayDao provideLoggedDayDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideLoggedDayDao(database));
  }
}

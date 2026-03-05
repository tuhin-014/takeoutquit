package com.vertexlabsolutions.takeoutquit.data.repository;

import com.vertexlabsolutions.takeoutquit.data.local.LoggedDayDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class TakeoutRepository_Factory implements Factory<TakeoutRepository> {
  private final Provider<LoggedDayDao> loggedDayDaoProvider;

  public TakeoutRepository_Factory(Provider<LoggedDayDao> loggedDayDaoProvider) {
    this.loggedDayDaoProvider = loggedDayDaoProvider;
  }

  @Override
  public TakeoutRepository get() {
    return newInstance(loggedDayDaoProvider.get());
  }

  public static TakeoutRepository_Factory create(Provider<LoggedDayDao> loggedDayDaoProvider) {
    return new TakeoutRepository_Factory(loggedDayDaoProvider);
  }

  public static TakeoutRepository newInstance(LoggedDayDao loggedDayDao) {
    return new TakeoutRepository(loggedDayDao);
  }
}

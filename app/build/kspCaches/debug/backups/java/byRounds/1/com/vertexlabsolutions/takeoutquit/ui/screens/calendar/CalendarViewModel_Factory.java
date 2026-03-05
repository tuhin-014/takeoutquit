package com.vertexlabsolutions.takeoutquit.ui.screens.calendar;

import com.vertexlabsolutions.takeoutquit.data.repository.SettingsRepository;
import com.vertexlabsolutions.takeoutquit.data.repository.TakeoutRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
    "KotlinInternalInJava"
})
public final class CalendarViewModel_Factory implements Factory<CalendarViewModel> {
  private final Provider<TakeoutRepository> repositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public CalendarViewModel_Factory(Provider<TakeoutRepository> repositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.repositoryProvider = repositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public CalendarViewModel get() {
    return newInstance(repositoryProvider.get(), settingsRepositoryProvider.get());
  }

  public static CalendarViewModel_Factory create(Provider<TakeoutRepository> repositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new CalendarViewModel_Factory(repositoryProvider, settingsRepositoryProvider);
  }

  public static CalendarViewModel newInstance(TakeoutRepository repository,
      SettingsRepository settingsRepository) {
    return new CalendarViewModel(repository, settingsRepository);
  }
}

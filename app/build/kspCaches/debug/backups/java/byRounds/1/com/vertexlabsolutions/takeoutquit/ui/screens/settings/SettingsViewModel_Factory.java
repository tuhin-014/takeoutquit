package com.vertexlabsolutions.takeoutquit.ui.screens.settings;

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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<TakeoutRepository> takeoutRepositoryProvider;

  public SettingsViewModel_Factory(Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<TakeoutRepository> takeoutRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.takeoutRepositoryProvider = takeoutRepositoryProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(settingsRepositoryProvider.get(), takeoutRepositoryProvider.get());
  }

  public static SettingsViewModel_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<TakeoutRepository> takeoutRepositoryProvider) {
    return new SettingsViewModel_Factory(settingsRepositoryProvider, takeoutRepositoryProvider);
  }

  public static SettingsViewModel newInstance(SettingsRepository settingsRepository,
      TakeoutRepository takeoutRepository) {
    return new SettingsViewModel(settingsRepository, takeoutRepository);
  }
}

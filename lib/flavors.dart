enum Flavor {
  developer,
  production,
}

class FlavorConfig {
  final Flavor flavor;
  final String name;
  final bool allThemesUnlocked;
  
  static FlavorConfig? _instance;
  
  factory FlavorConfig({
    required Flavor flavor,
    required String name,
    required bool allThemesUnlocked,
  }) {
    _instance ??= FlavorConfig._internal(
      flavor,
      name,
      allThemesUnlocked,
    );
    return _instance!;
  }
  
  FlavorConfig._internal(
    this.flavor,
    this.name,
    this.allThemesUnlocked,
  );
  
  static FlavorConfig get instance {
    assert(_instance != null, 'FlavorConfig debe ser inicializado primero');
    return _instance!;
  }
  
  static bool get isInitialized => _instance != null;
}

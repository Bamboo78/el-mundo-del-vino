import 'flavors.dart';
import 'main.dart' as app;

void main() {
  FlavorConfig(
    flavor: Flavor.developer,
    name: 'Desarrollador',
    allThemesUnlocked: true,
  );

  app.main();
}

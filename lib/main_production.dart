import 'flavors.dart';
import 'main.dart' as app;

void main() {
  FlavorConfig(
    flavor: Flavor.production,
    name: 'Producción',
    allThemesUnlocked: false,
  );

  app.main();
}

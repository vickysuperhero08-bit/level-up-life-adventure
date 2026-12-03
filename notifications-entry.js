import { LocalNotifications } from '@capacitor/local-notifications';

// Keep Capacitor's native bridge on window.Capacitor intact.
// The app's HTML loads this bundle before using the plugin.
window.LocalNotifications = LocalNotifications;

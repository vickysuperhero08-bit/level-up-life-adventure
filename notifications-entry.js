import { LocalNotifications } from '@capacitor/local-notifications';

// Use the plugin's official Capacitor v6 registration.
// Do not overwrite window.Capacitor: Android injects the native bridge there.
window.LocalNotifications = LocalNotifications;

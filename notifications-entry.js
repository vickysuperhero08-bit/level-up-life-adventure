import { Capacitor } from '@capacitor/core';
import { LocalNotifications } from '@capacitor/local-notifications';

// Expose the Capacitor runtime and the registered native notification plugin
// to the existing LEVEL UP application script.
window.Capacitor = Capacitor;
window.LocalNotifications = LocalNotifications;

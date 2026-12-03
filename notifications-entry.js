import { registerPlugin } from '@capacitor/core';

// Register the native LocalNotifications plugin through Capacitor's public
// registerPlugin() export. Do not replace window.Capacitor: the native bridge
// owns that global and it must remain untouched.
const LocalNotifications = registerPlugin('LocalNotifications');
window.LocalNotifications = LocalNotifications;

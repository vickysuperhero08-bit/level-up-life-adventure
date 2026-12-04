import { LocalNotifications } from '@capacitor/local-notifications';
import { registerPlugin } from '@capacitor/core';

window.LocalNotifications = LocalNotifications;
window.WidgetBridge = registerPlugin('WidgetBridge');

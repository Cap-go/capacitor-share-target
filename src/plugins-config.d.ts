// Source-only typing for `plugins.CapacitorShareTarget` in capacitor.config.ts. It feeds docgen
// (README "Plugin options") and is not emitted to dist, so the published declarations do not
// depend on `@capacitor/cli`.
/// <reference types="@capacitor/cli" />

export {};

declare module '@capacitor/cli' {
  export interface PluginsConfig {
    /**
     * Configuration for the Share Target plugin.
     */
    CapacitorShareTarget?: {
      /**
       * iOS only. The App Group identifier shared with your Share Extension. The plugin reads the
       * shared data from `UserDefaults` of this App Group.
       *
       * @since 0.1.0
       * @example "group.com.yourcompany.app"
       */
      appGroupId?: string;

      /**
       * Android only. Whether the plugin cleans up its copies of shared files under the app cache
       * directory `shared_files`.
       *
       * The cleanup runs once per app process, when the plugin first loads. It removes copies older
       * than 24 hours and keeps at most the 50 newest. After that, the plugin does not delete copies
       * for the rest of the process. Set to `false` to leave all deletion to your app. Android can
       * still clear cache files under storage pressure, so move a copy to persistent storage if you
       * need to keep it.
       *
       * @default true
       * @since 8.0.70
       * @example false
       */
      cleanupSharedFiles?: boolean;
    };
  }
}

# Capacitor Share Target Plugin: Receive Shared Content on iOS and Android

<a id="capgocapacitor-share-target"></a>

Let users share text, links, images and files from other apps straight into your Capacitor app, through the system share sheet on iOS and Android.

`@capgo/capacitor-share-target` is a Capacitor plugin for iOS and Android, usable in Ionic and plain Capacitor apps. On Android it receives content through intent filters. On iOS it reads what your Share Extension saves to an App Group.

<a href="https://capgo.app/?ref=plugin_share_target"><img src="https://capgo.app/readme-banner.svg?repo=Cap-go/capacitor-share-target" alt="Capgo - Build Capacitor apps with AI, ship updates instantly" /></a>

<div align="center">
  <p><b>Capgo</b>: push fixes to your Capacitor users in minutes, build signed iOS and Android apps without a Mac, and roll back in one click.</p>
  <h2><a href="https://capgo.app/register/?ref=plugin_share_target">➡️ Get started for free</a></h2>
  <p>14-day unlimited free trial. No credit card required</p>
</div>

> 🤖 **Building with an AI coding agent?** Install [Capgo skills](https://capgo.app/skills/?ref=plugin_share_target) so Claude Code, Codex, Cursor, Copilot, or Gemini CLI know how to install and use `@capgo/capacitor-share-target` in your Capacitor app: `npx skills add Cap-go/capgo-skills`. Then ask your agent: *"Add @capgo/capacitor-share-target to my Capacitor app and wire it up."* [Agent setup guides](https://capgo.app/agents/?ref=plugin_share_target) · [Hosted MCP](https://capgo.app/docs/ai/mcp/?ref=plugin_share_target)

<p align="center">
  <img src="https://raw.githubusercontent.com/Cap-go/capacitor-share-target/main/assets/github-social-preview.png" alt="@capgo/capacitor-share-target for Capacitor apps" width="300" />
</p>

## Built and maintained with AI

We build, improve and fix our plugins with heavy use of AI, so issues usually get fixed in under a day and pull requests get feedback the same day. A human still reviews, tests and merges 50+ pull requests daily.

- Most plugin issues get a fix pull request the same day, often within a couple of hours, and are usually resolved in one to two days.
- Every pull request goes through our AI review system, usually within minutes.
- Our AI pre-checks tests, code review, conventions and security, then a human reviews, tests and merges.
- A human, Martin, reviews, tests and merges 50+ pull requests every day.
- In the last 90 days, 95% of plugin issues were resolved.

[Learn more about how we build with AI](https://capgo.app/docs/plugins/ai-engineering/)

## Key features

- **Share event**: the `shareReceived` listener delivers the title, texts and files.
- **Files**: each shared file comes with its URI, name and MIME type. On iOS, your Share Extension must save these attachment details to the App Group.
- **Android**: receives content through intent filters you set for the MIME types you want.
- **iOS**: reads content saved by your Share Extension through an App Group set as `appGroupId`.
- **Platforms**: iOS and Android. iOS needs a Share Extension target. Not available on web.

## Documentation

Read the full [Capacitor Share Target plugin documentation](https://capgo.app/docs/plugins/share-target/) on the Capgo docs, or start with the [Capacitor Share Target getting started guide](https://capgo.app/docs/plugins/share-target/getting-started/).

<a id="compatibility"></a>

## Capacitor version compatibility

| Plugin version | Capacitor compatibility | Maintained |
| -------------- | ----------------------- | ---------- |
| v9.\*.\* | v9.\*.\* | ✅ |
| v8.\*.\* | v8.\*.\* | On demand |
| v7.\*.\*       | v7.\*.\*                | On demand   |
| v6.\*.\*       | v6.\*.\*                | ❌          |
| v5.\*.\*       | v5.\*.\*                | ❌          |

> **Note:** The major version of this plugin follows the major version of Capacitor. Use the version that matches your Capacitor installation (e.g., plugin v9 for Capacitor 9). Only the latest major version is actively maintained.

Upgrading an existing app from v8? Read [Migrating from v8 to v9](#migrating-from-v8-to-v9) before you run the install command, because v9 needs Capacitor 9 installed in the same step.

<a id="install"></a>

## Install the Capacitor Share Target plugin

You can use our AI-Assisted Setup to install the plugin. Add the Capgo skills to your AI tool using the following command:

```bash
npx skills add https://github.com/cap-go/capacitor-skills --skill capacitor-plugins
```

Then use the following prompt:

```text
Use the `capacitor-plugins` skill from `cap-go/capacitor-skills` to install the `@capgo/capacitor-share-target` plugin in my project.
```

If you prefer Manual Setup, install the plugin by running the following commands and follow the platform-specific instructions below:

```bash
npm install @capgo/capacitor-share-target
npx cap sync
```

## Configuration

<a id="android"></a>

### Android intent filters

Add the following to your `AndroidManifest.xml` inside the `<activity>` tag to allow your app to receive shared content:

```xml
<intent-filter>
    <action android:name="android.intent.action.SEND" />
    <category android:name="android.intent.category.DEFAULT" />
    <data android:mimeType="text/*" />
</intent-filter>
<intent-filter>
    <action android:name="android.intent.action.SEND" />
    <category android:name="android.intent.category.DEFAULT" />
    <data android:mimeType="image/*" />
</intent-filter>
<intent-filter>
    <action android:name="android.intent.action.SEND_MULTIPLE" />
    <category android:name="android.intent.category.DEFAULT" />
    <data android:mimeType="image/*" />
</intent-filter>
```

You can customize the `mimeType` to match the types of content you want to receive (e.g., `text/*`, `image/*`, `video/*`, `*/*`).

#### Plugin options

<docgen-config>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

Configuration for the Share Target plugin.

| Prop                     | Type                 | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | Default           | Since  |
| ------------------------ | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------- | ------ |
| **`appGroupId`**         | <code>string</code>  | iOS only. The App Group identifier shared with your Share Extension. The plugin reads the shared data from `UserDefaults` of this App Group.                                                                                                                                                                                                                                                                                                                                                                         |                   | 0.1.0  |
| **`cleanupSharedFiles`** | <code>boolean</code> | Android only. Whether the plugin cleans up its copies of shared files under the app cache directory `shared_files`. The cleanup runs once per app process, when the plugin first loads. It removes copies older than 24 hours and keeps at most the 50 newest. After that, the plugin does not delete copies for the rest of the process. Set to `false` to leave all deletion to your app. Android can still clear cache files under storage pressure, so move a copy to persistent storage if you need to keep it. | <code>true</code> | 8.0.70 |

### Examples

In `capacitor.config.json`:

```json
{
  "plugins": {
    "CapacitorShareTarget": {
      "appGroupId": "group.com.yourcompany.app",
      "cleanupSharedFiles": false
    }
  }
}
```

In `capacitor.config.ts`:

```ts
/// <reference types="@capgo/capacitor-share-target" />

import { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  plugins: {
    CapacitorShareTarget: {
      appGroupId: "group.com.yourcompany.app",
      cleanupSharedFiles: false,
    },
  },
};

export default config;
```

</docgen-config>

<a id="ios"></a>

### iOS Share Extension setup

For iOS, you need to create a Share Extension to receive shared content. This requires additional setup:

1. In Xcode, go to File > New > Target
2. Select "Share Extension" and click Next
3. Name it (e.g., "ShareExtension") and click Finish
4. Configure the Share Extension to save data to a shared App Group (e.g., `group.com.yourcompany.app`)
5. Configure the plugin in your `capacitor.config.ts` or `capacitor.config.json`:

```typescript
{
  plugins: {
    CapacitorShareTarget: {
      appGroupId: "group.com.yourcompany.app"
    }
  }
}
```

6. In your ShareViewController.swift, save the shared data using the key `"share-target-data"` or `"SharedData"` to UserDefaults with your app group ID

Example ShareViewController.swift:

```swift
import UIKit
import UniformTypeIdentifiers

class ShareViewController: UIViewController {
    let APP_GROUP_ID = "group.com.yourcompany.app"  // Same as in capacitor.config
    let APP_URL_SCHEME = "yourapp"  // Your app's URL scheme
    
    private var texts: [[String: Any]] = []
    private var files: [[String: Any]] = []

    override public func viewDidLoad() {
        super.viewDidLoad()
        
        guard let extensionItem = extensionContext?.inputItems.first as? NSExtensionItem,
              let attachments = extensionItem.attachments else {
            self.exit()
            return
        }

        Task {
            // Process attachments...
            // (See full implementation in issue examples)
            
            // Save to UserDefaults
            let shareData: [String: Any] = [
                "title": extensionItem.attributedTitle?.string ?? "",
                "texts": texts,
                "files": files
            ]
            
            let userDefaults = UserDefaults(suiteName: APP_GROUP_ID)
            userDefaults?.set(shareData, forKey: "share-target-data")
            userDefaults?.synchronize()
            
            // Open main app with your URL scheme
            let url = URL(string: "\(APP_URL_SCHEME)://share")!
            self.openURL(url)
        }
    }
    
    // ... rest of implementation
}
```

For detailed instructions, see the [iOS Share Extension documentation](https://developer.apple.com/documentation/uikit/uiactivityviewcontroller).

<a id="usage"></a>

## Usage: listen for shared content

```typescript
import { CapacitorShareTarget } from '@capgo/capacitor-share-target';

// Listen for shared content
CapacitorShareTarget.addListener('shareReceived', (event) => {
  console.log('Title:', event.title);
  console.log('Texts:', event.texts);

  event.files?.forEach(file => {
    console.log(`File: ${file.name}`);
    console.log(`Type: ${file.mimeType}`);
    console.log(`URI: ${file.uri}`);
  });
});
```

## Migrating from v8 to v9

v9 of `@capgo/capacitor-share-target` targets Capacitor 9. Update Capacitor and this plugin together, then sync the native projects:

```bash
npm install @capacitor/core@^9.0.0 @capacitor/cli@^9.0.0 @capacitor/ios@^9.0.0 @capacitor/android@^9.0.0 @capgo/capacitor-share-target@^9.0.0
npx cap sync
```

Capacitor 9 needs Node.js 24+, iOS 16+ (Xcode 27) and Android minSdk 26 / compileSdk 37. Follow the official [Capacitor 9 update guide](https://capacitorjs.com/docs/updating/9-0) for the app side changes.

No plugin API was removed: the JavaScript API of v9 is the same as v8.

<!-- capgo-related-plugins:start -->
## Related Capgo Plugins

### Related & complementary Capgo plugins

- [`@capgo/capacitor-file-opener`](https://github.com/Cap-go/capacitor-file-opener) ([docs](https://capgo.app/docs/plugins/file-opener/)) — Receiving files, images, and text shared into your Capacitor app from other apps. Incoming counterpart to `capacitor-file-sharer`.
- [`@capgo/capacitor-file-sharer`](https://github.com/Cap-go/capacitor-file-sharer) ([docs](https://capgo.app/docs/plugins/file-sharer/)) — Send/export files out via OS share sheet with `capacitor-file-sharer`; receive files shared into your app with `capacitor-share-target`.

<!-- capgo-related-plugins:end -->

<a id="api"></a>

## Capacitor Share Target plugin API

<docgen-index>

* [`addListener('shareReceived', ...)`](#addlistenersharereceived-)
* [`removeAllListeners()`](#removealllisteners)
* [`getPluginVersion()`](#getpluginversion)
* [Interfaces](#interfaces)

</docgen-index>

<docgen-api>
<!--Update the source file JSDoc comments and rerun docgen to update the docs below-->

Capacitor Share Target Plugin interface.

This plugin allows your application to receive content shared from other apps.
Users can share text, URLs, and files to your app from other applications.

### addListener('shareReceived', ...)

```typescript
addListener(eventName: 'shareReceived', listenerFunc: (event: ShareReceivedEvent) => void) => Promise<PluginListenerHandle>
```

Listen for shareReceived event.

Registers a listener that will be called when content is shared to the application
from another app. The callback receives event data containing title, texts, and files.

| Param              | Type                                                                                  | Description                                                  |
| ------------------ | ------------------------------------------------------------------------------------- | ------------------------------------------------------------ |
| **`eventName`**    | <code>'shareReceived'</code>                                                          | The event name. Must be 'shareReceived'.                     |
| **`listenerFunc`** | <code>(event: <a href="#sharereceivedevent">ShareReceivedEvent</a>) =&gt; void</code> | Callback function invoked when content is shared to the app. |

**Returns:** <code>Promise&lt;<a href="#pluginlistenerhandle">PluginListenerHandle</a>&gt;</code>

**Since:** 0.1.0

--------------------


### removeAllListeners()

```typescript
removeAllListeners() => Promise<void>
```

Remove all listeners for this plugin.

**Since:** 0.1.0

--------------------


### getPluginVersion()

```typescript
getPluginVersion() => Promise<{ version: string; }>
```

Get the native Capacitor plugin version.

Returns the current version of the native plugin implementation.

**Returns:** <code>Promise&lt;{ version: string; }&gt;</code>

**Since:** 0.1.0

--------------------


### Interfaces


#### PluginListenerHandle

| Prop         | Type                                      |
| ------------ | ----------------------------------------- |
| **`remove`** | <code>() =&gt; Promise&lt;void&gt;</code> |


#### ShareReceivedEvent

Event data received when content is shared to the application.

| Prop        | Type                      | Description                                      | Since |
| ----------- | ------------------------- | ------------------------------------------------ | ----- |
| **`title`** | <code>string</code>       | The title of the shared content.                 | 0.1.0 |
| **`texts`** | <code>string[]</code>     | Array of text content shared to the application. | 0.1.0 |
| **`files`** | <code>SharedFile[]</code> | Array of files shared to the application.        | 0.2.0 |


#### SharedFile

Represents a file shared to the application.

| Prop           | Type                | Description                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | Since |
| -------------- | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----- |
| **`uri`**      | <code>string</code> | The URI of the shared file. On Android/iOS this will be a file path or data URL. On web this will be a cached URL accessible via fetch. On Android, a file path points to a copy under the app cache directory `shared_files`. By default (`cleanupSharedFiles: true` in the plugin config), the plugin deletes copies older than 24 hours and keeps at most the 50 newest, once per app process when the plugin first loads. It does not delete copies after that, so delete each copy once you have processed it. | 0.1.0 |
| **`name`**     | <code>string</code> | The name of the shared file, with or without extension.                                                                                                                                                                                                                                                                                                                                                                                                                                                             | 0.1.0 |
| **`mimeType`** | <code>string</code> | The MIME type of the shared file.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   | 0.1.0 |

</docgen-api>

## Example

On Android, successful copies live under the app cache directory `shared_files`. Once per app process, when the plugin first loads, it removes copies older than 24 hours and keeps at most the 50 newest. After that first cleanup, the plugin does not delete copies for the rest of that process, so a new share does not remove a path you already received. To turn off the plugin cleanup, set `cleanupSharedFiles: false` under `plugins.CapacitorShareTarget` in your Capacitor config. Android can still clear cache files under storage pressure, so move a copy to persistent storage if you need to keep it. When `files[].uri` is a path under that directory, delete it after you finish processing so large shares do not fill storage. If copying fails, `files[].uri` may be the original content URI instead.

Here's a complete example of handling shared content in your app:

```typescript
import { CapacitorShareTarget } from '@capgo/capacitor-share-target';
import { Capacitor } from '@capacitor/core';

export class ShareService {
  async initialize() {
    // Only add listener on native platforms
    if (Capacitor.isNativePlatform()) {
      await CapacitorShareTarget.addListener('shareReceived', this.handleSharedContent);
    }
  }

  private handleSharedContent(event: ShareReceivedEvent) {
    console.log('Received shared content!');

    // Handle shared text
    if (event.texts.length > 0) {
      console.log('Shared text:', event.texts[0]);
      // Process the shared text (e.g., URL, note, etc.)
    }

    // Handle shared files
    if (event.files.length > 0) {
      event.files.forEach(async (file) => {
        console.log(`Processing file: ${file.name}`);

        if (file.mimeType.startsWith('image/')) {
          // Handle image files
          await this.processImage(file.uri);
        } else if (file.mimeType.startsWith('video/')) {
          // Handle video files
          await this.processVideo(file.uri);
        }
      });
    }
  }

  private async processImage(uri: string) {
    // Your image processing logic here
  }

  private async processVideo(uri: string) {
    // Your video processing logic here
  }

  async cleanup() {
    await CapacitorShareTarget.removeAllListeners();
  }
}
```

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md).

## License

MIT

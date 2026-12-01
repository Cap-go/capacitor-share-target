// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapgoCapacitorShareTarget",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapgoCapacitorShareTarget",
            targets: ["CapacitorShareTargetPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "CapacitorShareTargetPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/CapacitorShareTargetPlugin"),
        .testTarget(
            name: "CapacitorShareTargetPluginTests",
            dependencies: ["CapacitorShareTargetPlugin"],
            path: "ios/Tests/CapacitorShareTargetPluginTests")
    ]
)

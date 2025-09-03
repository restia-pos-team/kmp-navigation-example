import SwiftUI

@main
struct iOSApp: App {
    @StateObject private var navigator: AppNavigatorImpl = .init()
    
    var body: some Scene {
        WindowGroup {
            ContentView(navigator: navigator)
        }
    }
}

import SwiftUI
import Shared

struct ContentView: View {
    @State private var showContent = false
    @ObservedObject private var navigator: AppNavigatorImpl
    private let presenter: HomePresenter
    
    init(
        navigator: AppNavigatorImpl
    ) {
        self.navigator = navigator
        self.presenter = HomePresenter(navigator: navigator)
    }
    
    var body: some View {
        NavigationStack(path: $navigator.navigationPath) {
            VStack {
                Button("Destination 1") {
                    presenter.onAction(
                        action: HomePresenter.ActionNavigateToDetail1(text: "Navigating from iOS")
                    )
                }
                .buttonStyle(.bordered)
                
                Button("Destination 2") {
                    presenter.onAction(
                        action: HomePresenter.ActionNavigateToDetail2()
                    )
                }
                .buttonStyle(.bordered)
            }
            .navigationDestination(for: AppRoute.Detail1.self) { route in
                Destination1(text: route.text)
            }
            .navigationDestination(for: AppRoute.Detail2.self) { _ in
                Destination2()
            }
        }
    }
}

struct Destination1: View {
    private let text: String
    
    init(text: String) {
        self.text = text
    }
    
    var body: some View {
        Text(text)
    }
}

struct Destination2: View {
    var body: some View {
        Text("Destination 2")
    }
}

//struct ContentView_Previews: PreviewProvider {
//    static var previews: some View {
//        ContentView()
//    }
//}

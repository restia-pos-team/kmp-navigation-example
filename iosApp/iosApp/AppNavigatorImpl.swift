//
// Created by elfo on 3/9/25.
//

import Foundation
import Shared
import SwiftUI

class AppNavigatorImpl : ObservableObject, AppNavigator {
    @Published var navigationPath: NavigationPath = NavigationPath()

    func goTo(route: AppRoute) {
        switch onEnum(of: route) {
        case .home:
            break
        case .detail1(let detail1):
            navigationPath.append(detail1)
        case .detail2(let detail2):
            navigationPath.append(detail2)
        }
    }
}


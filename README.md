# NIT3213 Final Assignment - Android Application Development

## Project Overview
This Android application is the final assignment for the NIT3213 module. It demonstrates proficiency in API integration, user interface design, and Android development best practices. The app interacts with the `vu-nit3213-api` and consists of three main screens:
1. **Login Screen:** Authenticates the user and retrieves a secure `keypass`.
2. **Dashboard Screen:** Displays a list of historical events fetched via the API using a `RecyclerView`.
3. **Details Screen:** Presents full information about a selected historical event seamlessly using Intent extras.

## Architecture & Technologies
The project strictly follows **Clean Architecture** and the **MVVM (Model-View-ViewModel)** design pattern to ensure scalability and maintainability.

* **Language:** Kotlin
* **Dependency Injection:** [Koin](https://insert-koin.io/) (Lightweight DI framework for Kotlin)
* **Network/API:** [Retrofit2](https://square.github.io/retrofit/) & [Gson](https://github.com/google/gson)
* **Asynchronous Programming:** Kotlin Coroutines & `viewModelScope`
* **UI Components:** XML Layouts, RecyclerView, CardView, Material Design
* **Unit Testing:** JUnit4, [MockK](https://mockk.io/) (for mocking dependencies), Robolectric (for UI component testing)

## How to Build and Run
### Prerequisites
* Android Studio (Jellyfish or newer recommended).
* Minimum SDK: API 24 (Android 7.0)
* Target SDK: API 34
* An active internet connection (for API calls).

### Setup Instructions
1. **Clone the repository:**
   ```bash
   git clone https://github.com/SympleGuy/NIT3213-Assignment2.git
2. **Open the project:**
    * Launch Android Studio
    * Select `File > Open` and navigate to the cloned directory
3. **Sync Dependencies**
    * Android Studio will prompt you to sync the Gradle files. If not, click the `Sync Project with Gradle Files` icon in the toolbar
4. **Run the App**
    * Connect a physical Android device or start an Android Emulator 
    * Click the green `Run 'app'` button (Shift + F10)

## Usage (Authentication)
To access the Dashboard, please use the following credentials on the Login Screen:
* Username: `s8131699`
* Password: `Quoc Anh`
* Note: The application is configured to hit the `/sydney/auth` endpoint as per the class location requirement

## Testing
* Unit tests have been implemented for critical components, focusing on the `ViewModels` and `Repository` to ensure robust business logic and API handling. To run the tests:
    * Navigate to `app/src/test/java`
    * Right-click on the test package and select `Run 'Tests in...' with Coverage`

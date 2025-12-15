import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { CommonModule } from '@angular/common'; // Added explicit import
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

import { AppRoutingModule } from './app-routing-module';
import { AppComponent } from './app';
import { LoginComponent } from './login/login';
import { TasksComponent } from './tasks/tasks';
import { HomeComponent } from './home/home';
import { RegisterComponent } from './register/register';

@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    TasksComponent,
    HomeComponent,
    RegisterComponent
  ],
  imports: [
    BrowserModule,
    CommonModule,
    FormsModule,
    HttpClientModule,
    AppRoutingModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }

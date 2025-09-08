import { Component, signal } from '@angular/core';
import { RouterOutlet, RouterModule } from '@angular/router';

@Component({
  selector: 'app-home',
  standalone: true,
  imports: [RouterOutlet, RouterModule], // ⚡ importante!
  templateUrl: './home.html',
  styleUrls: ['./home.css']
})
export class Home {
  protected readonly title = signal('frontend');
}

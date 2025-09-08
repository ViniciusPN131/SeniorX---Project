import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RouteSchedules } from './route-schedules';

describe('RouteSchedules', () => {
  let component: RouteSchedules;
  let fixture: ComponentFixture<RouteSchedules>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RouteSchedules]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RouteSchedules);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

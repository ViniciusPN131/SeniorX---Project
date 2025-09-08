import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RidesRoutes } from './rides-routes';

describe('RidesRoutes', () => {
  let component: RidesRoutes;
  let fixture: ComponentFixture<RidesRoutes>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RidesRoutes]
    })
    .compileComponents();

    fixture = TestBed.createComponent(RidesRoutes);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

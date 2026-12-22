import { Component, inject } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

@Component({
  selector: 'app-page-placeholder',
  standalone: true,
  template: `<section class="page-heading"><p class="eyebrow">WANDERLOG</p><h1>{{ title }}</h1><p class="description">Gérez et explorez vos données de {{ title.toLowerCase() }}.</p></section><section class="empty-panel"><span class="panel-icon">✦</span><h2>Votre espace {{ title.toLowerCase() }}</h2><p>Le contenu de cette page sera bientôt disponible.</p></section>`,
  styles: [`:host{display:block}.page-heading{margin:0 0 29px}.eyebrow{margin:0 0 9px;color:#43805e;font-size:10px;font-weight:750;letter-spacing:1.5px}h1{margin:0;color:#1d3328;font-size:30px;line-height:1.2;letter-spacing:-.8px}.description{margin:9px 0 0;color:#7a8880;font-size:13px}.empty-panel{display:grid;justify-items:center;min-height:245px;align-content:center;padding:30px;border:1px solid #e7ece7;border-radius:14px;background:#fff;text-align:center}.panel-icon{display:grid;place-items:center;width:38px;height:38px;border-radius:12px;background:#edf5ef;color:#37805a;font-size:19px}h2{margin:16px 0 6px;color:#34483b;font-size:16px}.empty-panel p{margin:0;color:#89958e;font-size:12px}@media(max-width:650px){h1{font-size:25px}.empty-panel{min-height:210px}}`],
})
export class PagePlaceholderComponent {
  private readonly route = inject(ActivatedRoute);
  readonly title = String(this.route.snapshot.data['title'] ?? 'Tableau de bord');
}

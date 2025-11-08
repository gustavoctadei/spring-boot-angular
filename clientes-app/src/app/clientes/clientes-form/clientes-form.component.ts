import { Component, OnInit } from '@angular/core';

import { Cliente } from '../cliente'
import { ClientesService } from '../../clientes.service';
import { ActivatedRoute, Router } from '@angular/router';

@Component({
  selector: 'app-clientes-form',
  standalone: false,
  templateUrl: './clientes-form.component.html',
  styleUrl: './clientes-form.component.css'
})
export class ClientesFormComponent implements OnInit {

  cliente?: Cliente;
  success: boolean = false;
  errors?: String[];
  id?: number;

  constructor(
    private service: ClientesService,
    private router: Router,
    private activatedRoute: ActivatedRoute
  ) {

    this.cliente = new Cliente()
  }

  ngOnInit(): void {
    this.activatedRoute.params.subscribe(params => {
      
      if (params && params['id']) {
        this.id = params['id'];
        this.service
          .getClienteById(this.id!)
          .subscribe( 
            response => this.cliente = response,
            errorResponse => this.cliente = new Cliente()
          )
      }
    
    });
  }

  voltarParaListagem() {
    this.router.navigate(['/clientes/lista']);
  }

  onSubmit() {
    if (this.id) {
      this.service
        .atualizar(this.cliente)
        .subscribe(
          response => {
            this.success = true;
            this.errors = [];
          },
          errorResponse => {
            this.errors = ['Erro ao atualizar o cliente.']
          }
        );

    } else {
      this.service
      .salvar(this.cliente)
      .subscribe(
        response => {
          this.success = true;
          this.errors = [];
          this.cliente = response;
        },
        errorResponse => {
          this.errors = errorResponse.error.errors;
          this.success = false;
        }
      );
    }
  }

}

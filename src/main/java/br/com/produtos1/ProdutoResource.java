package br.com.produtos1;

import jakarta.annotation.security.RolesAllowed;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;
import java.util.List;

import java.awt.*;

@Path("/api/produtos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProdutoResource {
    @GET
    @RolesAllowed({"USER", "ADMIN"})
    public List<Produto> listar() {
        return Produto.listAll();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"USER", "ADMIN"})
    public Produto buscarPorId(@PathParam("id") Long id) {
        Produto produto = Produto.findById(id);
        if (produto == null) {
            throw new NotFoundException("Produto não encontrado");
        }
        return produto;
    }

    @POST
    @Transactional
    @RolesAllowed("ADMIN")
    public Response criar(ProdutoRequest request) {
        Produto produto = new Produto();
        produto.nome = request.nome();
        produto.preco = request.preco();
        produto.persist();

        return Response.created(URI.create("/api/produtos/" + produto.id))
                .entity(produto).build();
    }

    @PUT
    @Transactional
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Produto atualizar(@PathParam("id") Long id, ProdutoRequest request) {
        Produto produto = new Produto();

        if(produto == null) {
            throw new NotFoundException("Produto não encontrado");
        }

        produto.nome = request.nome();
        produto.preco = request.preco();

        produto.persist();

        return produto;

    }

    @DELETE
    @Transactional
    @Path("/{id}")
    @RolesAllowed("ADMIN")
    public Response deletar(@PathParam("id") Long id) {
        boolean deletado = Produto.deleteById(id);
        if(!deletado) {
            throw new NotFoundException("Produto não encontrado.");
        }
        return Response.noContent().build();
    }


}

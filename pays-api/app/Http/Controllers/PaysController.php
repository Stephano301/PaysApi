<?php

namespace App\Http\Controllers;

use App\Models\Pays;
use Illuminate\Http\Request;
use Illuminate\Http\JsonResponse;

class PaysController extends Controller
{
    // GET /api/pays — Liste tous les pays
    public function index(): JsonResponse
    {
        return response()->json(Pays::all());
    }

    // GET /api/pays/{id} — Affiche un pays
    public function show(Pays $pays): JsonResponse
    {
        return response()->json($pays);
    }

    // POST /api/pays — Crée un pays
    public function store(Request $request): JsonResponse
    {
        $data = $request->validate([
            'nom'           => 'required|string|unique:pays,nom',
            'capitale'      => 'required|string',
            'population'    => 'required|integer|min:1',
            'superficie_km2'=> 'required|numeric|min:0.1',
            'continent'     => 'required|string',
        ]);

        return response()->json(Pays::create($data), 201);
    }

    // PUT /api/pays/{id} — Modifie un pays
    public function update(Request $request, Pays $pays): JsonResponse
    {
        $data = $request->validate([
            'nom'           => 'required|string|unique:pays,nom,' . $pays->id,
            'capitale'      => 'required|string',
            'population'    => 'required|integer|min:1',
            'superficie_km2'=> 'required|numeric|min:0.1',
            'continent'     => 'required|string',
        ]);

        $pays->update($data);
        return response()->json($pays);
    }

    // DELETE /api/pays/{id} — Supprime un pays
    public function destroy(Pays $pays): JsonResponse
    {
        $pays->delete();
        return response()->json(null, 204);
    }
}
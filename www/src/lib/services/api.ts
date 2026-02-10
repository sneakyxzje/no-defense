export type Fetch = typeof fetch;
const BASE_URL = 'http://localhost:8080/api/v1';
const handleResponse = async <T>(response: Response): Promise<T> => {
	const text = await response.text();
	let data;
	try {
		data = text ? JSON.parse(text) : {};
	} catch {
		data = { message: text };
	}

	if (!response.ok) {
		const errorMessage = (data && data.message) || `HTTP Error: ${response.status}`;
		throw {
			message: errorMessage,
			status: response.status,
			data: data
		};
	}

	return data as T;
};
const request = async <T>(
	url: string,
	options: RequestInit,
	fetcher: Fetch = fetch
): Promise<T> => {
	const headers = { ...options.headers } as Record<string, string>;
	let _body = options.body;
	if (options.body) {
		headers['Content-Type'] = 'application/json';
		_body = JSON.stringify(options.body);
	}

	const _options = {
		...options,
		credentials: 'include' as RequestCredentials,
		headers: headers,
		body: _body as BodyInit
	};
	const _url = `${BASE_URL}/${url}`;
	const response = await fetcher(_url, _options);
	return handleResponse<T>(response);
};

export const api = {
	get: async <T>(url: string, fetcher?: Fetch, _headers?: Record<string, string>): Promise<T> => {
		return request<T>(url, { method: 'GET', headers: _headers }, fetcher);
	},

	post: async <T, D>(
		endpoint: string,
		data: D,
		customFetch: Fetch = fetch,
		extraHeaders?: Record<string, string>
	): Promise<T> => {
		return request<T>(
			endpoint,
			{
				method: 'POST',
				body: data as BodyInit,
				headers: extraHeaders
			},
			customFetch
		);
	},

	put: async <T, D>(
		endpoint: string,
		data: D,
		customFetch: Fetch = fetch,
		extraHeaders?: Record<string, string>
	): Promise<T> => {
		return request<T>(
			endpoint,
			{ method: 'PUT', body: data as BodyInit, headers: extraHeaders },
			customFetch
		);
	},

	patch: async <T, D>(
		endpoint: string,
		data: D,
		customFetch: Fetch = fetch,
		extraHeaders?: Record<string, string>
	): Promise<T> => {
		return request<T>(
			endpoint,
			{ method: 'PATCH', body: data as BodyInit, headers: extraHeaders },
			customFetch
		);
	},

	delete: async <T, D>(
		endpoint: string,
		data: D,
		customFetch: Fetch = fetch,
		extraHeaders?: Record<string, string>
	): Promise<T> => {
		return request<T>(
			endpoint,
			{ method: 'DELETE', body: data as BodyInit, headers: extraHeaders },
			customFetch
		);
	}
};
